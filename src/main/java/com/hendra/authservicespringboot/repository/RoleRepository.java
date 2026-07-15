package com.hendra.authservicespringboot.repository;

import com.hendra.authservicespringboot.dto.ERole;
import com.hendra.authservicespringboot.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, String> {
    Optional<Role> findRoleByRole(ERole role);
}
