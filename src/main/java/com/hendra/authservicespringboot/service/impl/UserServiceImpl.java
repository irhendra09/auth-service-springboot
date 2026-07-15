package com.hendra.authservicespringboot.service.impl;

import com.hendra.authservicespringboot.entity.User;
import com.hendra.authservicespringboot.repository.UserCredentialRepository;
import com.hendra.authservicespringboot.repository.UserRepository;
import com.hendra.authservicespringboot.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Date;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserCredentialRepository userCredentialRepository;

    @Override
    public void createUser(User user) {

        userRepository.save(user);
    }

    @Override
    public UserDetails getUserById(String id) {
        return userCredentialRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
    }

    @Override
    public User updateUser(User user) {
        User userUpdate = userRepository.findById(user.getId()).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
        userUpdate.setFullName(user.getFullName());
        userUpdate.setUpdateAt(new Date().toInstant());
        return null;
    }
}
