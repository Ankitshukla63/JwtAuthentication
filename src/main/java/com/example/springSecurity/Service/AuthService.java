package com.example.springSecurity.Service;

import com.example.springSecurity.Repository.RoleRepository;
import com.example.springSecurity.Repository.UserRepository;
import com.example.springSecurity.dto.UserRegisterRequestDto;
import com.example.springSecurity.dto.UserRegisterResponseDto;
import com.example.springSecurity.entity.Role;
import com.example.springSecurity.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthService {
    private UserRepository userRepository;
    private RoleRepository roleRepository;
    private PasswordEncoder passwordEncoder;

    @Autowired
    public AuthService(
            UserRepository userRepository,
            RoleRepository roleRepository,PasswordEncoder passwordEncoder ){
        this.userRepository=userRepository;
        this.roleRepository=roleRepository;
        this.passwordEncoder=passwordEncoder;

    }

    public UserRegisterResponseDto register(
            UserRegisterRequestDto userRegisterRequestDto){
        User user =new User();
        user.setUsername(userRegisterRequestDto.getUsername());
        //do not store raw password first encode raw pass
        String encodePassword=
                passwordEncoder.encode(userRegisterRequestDto.getPassword());
        //set passdword in db
        user.setPassword(encodePassword);
        user.setEnabled(true);

        //set role
        Role role= roleRepository.findByName("ROLE_USER").get();
        user.getRoles().add(role);

        userRepository.save(user);

        UserRegisterResponseDto userRegisterResponseDto=
                new UserRegisterResponseDto();
        userRegisterResponseDto.setUsername(user.getUsername());
        userRegisterResponseDto.setMassage("User saved successfully");

        return userRegisterResponseDto;
    }


}
