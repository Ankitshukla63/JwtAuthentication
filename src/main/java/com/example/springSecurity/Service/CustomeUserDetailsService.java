package com.example.springSecurity.Service;

import com.example.springSecurity.Repository.UserRepository;
import com.example.springSecurity.entity.CustomeUserDetails;
import com.example.springSecurity.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomeUserDetailsService  implements UserDetailsService {

    private UserRepository userRepository;
    @Autowired
    public CustomeUserDetailsService(UserRepository userRepository){
        this.userRepository=userRepository;
    }
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "User not Found"
                ));
        return new CustomeUserDetails(user);
    }
}
