package com.cengo.muzayedebackendv2.security;

import com.cengo.muzayedebackendv2.domain.dto.UserDTO;
import com.cengo.muzayedebackendv2.mapper.UserMapper;
import com.cengo.muzayedebackendv2.service.UserService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;


@Component
public class UserDetailServiceImpl implements UserDetailsService {
    private final UserService userService;
    private final UserMapper userMapper;

    public UserDetailServiceImpl(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
        UserDTO user = userService.getUserByEmail(email);
        return userMapper.convertToUserPrincipal(user);
    }
}
