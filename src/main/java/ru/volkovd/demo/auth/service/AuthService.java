package ru.volkovd.demo.auth.service;


import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ru.volkovd.demo.auth.config.UserDetailsImpl;
import ru.volkovd.demo.user.model.User;
import ru.volkovd.demo.user.service.UserService;

@Service
@RequiredArgsConstructor
public class AuthService implements UserDetailsService {
    private final UserService userService;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userService.findByEmail(email);
        return UserDetailsImpl.build(user);
    }
}