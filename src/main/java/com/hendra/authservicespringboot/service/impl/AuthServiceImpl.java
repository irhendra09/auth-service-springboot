package com.hendra.authservicespringboot.service.impl;

import com.hendra.authservicespringboot.dto.ERole;
import com.hendra.authservicespringboot.entity.Role;
import com.hendra.authservicespringboot.entity.UserCredential;
import com.hendra.authservicespringboot.exception.EmailAlreadyExistsException;
import com.hendra.authservicespringboot.dto.RegisterRequest;
import com.hendra.authservicespringboot.entity.User;
import com.hendra.authservicespringboot.repository.UserCredentialRepository;
import com.hendra.authservicespringboot.repository.UserRepository;
import com.hendra.authservicespringboot.service.AuthService;
import com.hendra.authservicespringboot.service.RoleService;
import com.hendra.authservicespringboot.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserCredentialRepository userCredentialRepository;

    private final RoleService roleService;
    private final UserService userService;

    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void registerUser(RegisterRequest request) {
        if (userCredentialRepository.existsUserCredentialByEmail(request.getEmail())) throw new EmailAlreadyExistsException("Email is already registered: "+ request.getEmail());
        Role role = roleService.getOrSave(ERole.ROLE_USER);

        UserCredential userCredential = UserCredential.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .roles(List.of(role))
                .build();
        userCredentialRepository.saveAndFlush(userCredential);

        User user = User.builder()
                .userCredential(userCredential)
                .fullName(request.getFullName())
                .email(request.getEmail())
                .enable(true)
                .build();
        userService.createUser(user);
    }
}
