package com.hendra.authservicespringboot.service;

import com.hendra.authservicespringboot.dto.RegisterRequest;

public interface AuthService {
    void registerUser(RegisterRequest request);
}
