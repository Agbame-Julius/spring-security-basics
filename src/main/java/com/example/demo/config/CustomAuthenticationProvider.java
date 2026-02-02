//package com.example.demo.config;
//
//import org.jspecify.annotations.Nullable;
//import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
//import org.springframework.security.authentication.AuthenticationProvider;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.AuthenticationException;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//
//@Component
//public class CustomAuthenticationProvider implements AuthenticationProvider {
//    @Override
//    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
//        String username = authentication.getName();
//        String password = String.valueOf(authentication.getCredentials());
//
//        //checking if the password and username matches
//        if("Kojo".equals(username) && "kojo".equals(password)){
//            return new UsernamePasswordAuthenticationToken(
//                    username,
//                    password,
//                    List.of());
//            }
//        throw new AuthenticationCredentialsNotFoundException("Error");
//    }
//
//    @Override
//    public boolean supports(Class<?> authentication) {
//        return UsernamePasswordAuthenticationToken
//                .class
//                .isAssignableFrom(authentication);
//    }
//}
