package com.hendra.authservicespringboot.service.impl;

import com.hendra.authservicespringboot.dto.ERole;
import com.hendra.authservicespringboot.entity.Role;
import com.hendra.authservicespringboot.repository.RoleRepository;
import com.hendra.authservicespringboot.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    @Override
    public Role getOrSave(ERole erole) {
        Role roleExist = roleRepository.findRoleByRole(erole).orElse(null);
        if (roleExist != null) return roleExist;
        Role role = Role.builder()
                .role(erole)
                .build();

        return roleRepository.save(role);
    }
}
