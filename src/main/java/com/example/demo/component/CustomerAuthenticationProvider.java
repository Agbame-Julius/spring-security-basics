//package com.example.demo.component;
//
//import org.jspecify.annotations.Nullable;
//import org.springframework.security.authentication.AuthenticationProvider;
//import org.springframework.security.authentication.BadCredentialsException;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.AuthenticationException;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Component;
//
//import java.util.Objects;
//
//@Component
//public class CustomerAuthenticationProvider implements AuthenticationProvider {
//
//    private final UserDetailsService userDetailsService;
//    private final PasswordEncoder passwordEncoder;
//
//    public CustomerAuthenticationProvider(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
//        this.userDetailsService = userDetailsService;
//        this.passwordEncoder = passwordEncoder;
//    }
//
//    @Override
//    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
//        String username = authentication.getName();
//        String password = Objects.requireNonNull(authentication.getCredentials()).toString();
//
//        // load the user details
//        UserDetails user = userDetailsService.loadUserByUsername(username);
//
//        if(passwordEncoder.matches(user.getPassword(), password)){
//            return new UsernamePasswordAuthenticationToken(
//                    username,
//                    password,
//                    user.getAuthorities()
//            );
//        }else {
//            throw new BadCredentialsException("Something went wrong");
//        }
//    }
//
//    @Override
//    public boolean supports(Class<?> authentication) {
//        return false;
//    }
//}
