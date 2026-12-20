package com.example.springSecurity.Service;

import com.example.springSecurity.Repository.RoleRepository;
import com.example.springSecurity.entity.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoleService {
    private RoleRepository roleRepository;
    @Autowired
    public RoleService(RoleRepository roleRepository){
        this.roleRepository=roleRepository;
    }

    public void addRole(Role role){
        roleRepository.save(role);
    }
}
