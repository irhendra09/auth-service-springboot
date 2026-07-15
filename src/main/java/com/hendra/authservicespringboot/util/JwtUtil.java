package com.hendra.authservicespringboot.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.hendra.authservicespringboot.dto.JwtClaim;
import com.hendra.authservicespringboot.entity.User;
import com.hendra.authservicespringboot.entity.UserCredential;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Component
@Slf4j
public class JwtUtil {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.accsess-token-expiration}")
    private long accessTokenExp;

    @Value("${app.jwt.refresh-token-expiration}")
    private long refreshTokenExp;
    @Value("${spring.application.name}")
    private String appName;

    public String generateAccessToken(UserCredential user){
        return generateToken(user, accessTokenExp);
    }

    public String generateRefreshToken(UserCredential user){
        return generateToken(user, refreshTokenExp);
    }


    public boolean verifyJwtToken(String token){
        try{
            Algorithm algorithm = Algorithm.HMAC512(secret);
            JWTVerifier verifier = JWT.require(algorithm).build();
            DecodedJWT decodedJWT = verifier.verify(token);
            return decodedJWT.getIssuer().equals(appName);
        }catch (JWTCreationException e){
            log.error("Invalid verification JWT: {}", e.getMessage());
            return false;
        }
    }


    public JwtClaim getUserByToken(String token){
        try {
            Algorithm algorithm = Algorithm.HMAC512(secret);
            JWTVerifier verifier = JWT.require(algorithm).build();
            DecodedJWT decodedJWT = verifier.verify(token);

            List<String> roles = decodedJWT.getClaim("roles").asList(String.class);

            return JwtClaim.builder()
                    .userId(decodedJWT.getSubject())
                    .roles(roles)
                    .build();
        }catch (JWTCreationException e){
            log.error("Invalid verification JWT: {}", e.getMessage());
            return null;
        }
    }

    private String generateToken(UserCredential user, long expiration){
        try{
            Algorithm algorithm = Algorithm.HMAC512(secret);
            List<String> roles = user.getRoles()
                    .stream()
                    .map(role -> role.getRole().name()).toList();
            return JWT.create()
                    .withIssuer(appName)
                    .withSubject(user.getId())
                    .withExpiresAt(Instant.now().plusSeconds(expiration))
                    .withClaim("roles",roles)
                    .sign(algorithm);
        }catch (JWTCreationException e){
            log.error("Error while creating jwt token: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

}
