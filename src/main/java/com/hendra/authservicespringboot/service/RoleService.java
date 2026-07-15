package com.hendra.authservicespringboot.service;

import com.hendra.authservicespringboot.dto.ERole;
import com.hendra.authservicespringboot.entity.Role;

public interface RoleService {
    Role getOrSave(ERole role);
}
