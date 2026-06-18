package com.bai1.service;

import com.bai1.model.User;
import com.bai1.repository.UserRepository;
import com.bai1.security.UserPrincipal;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.List;

public class UserDetailServiceCustom implements UserDetailsService {
    private final UserRepository userRepository;

    public UserDetailServiceCustom(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
        User user = userRepository
                .findByUsername(username)
                .orElseThrow(()->
                        new UsernameNotFoundException(
                                "Không tìm thấy tài khoản "+ username
                        ));
        List<GrantedAuthority> authorities =
                List.of(new SimpleGrantedAuthority(
                        "ROLE" + user.getRole()
                ));
        return new UserPrincipal(
                user,
                authorities
        );
    }
}
