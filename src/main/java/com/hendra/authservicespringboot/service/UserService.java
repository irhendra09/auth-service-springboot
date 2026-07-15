package com.hendra.authservicespringboot.service;

import com.hendra.authservicespringboot.entity.User;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserService {
    void createUser(User user);
    UserDetails getUserById (String id);
    User updateUser(User user);


}
