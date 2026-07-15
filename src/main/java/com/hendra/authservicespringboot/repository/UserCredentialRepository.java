package com.hendra.authservicespringboot.repository;

import com.hendra.authservicespringboot.entity.UserCredential;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserCredentialRepository extends JpaRepository<UserCredential, String> {
    boolean existsUserCredentialByEmail(String email);
}
