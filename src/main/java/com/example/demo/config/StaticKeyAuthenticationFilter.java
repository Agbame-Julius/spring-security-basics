package com.example.demo.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.logging.Logger;

/**
 * this class checks to see if the  authorization key is valid in the request header
 */
@Component
public class StaticKeyAuthenticationFilter implements Filter {
    private final Logger logger  = Logger.getLogger(StaticKeyAuthenticationFilter.class.getName());
    @Value("${authorization.key}")
    private String authorizationKey;
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        var httpRequest = (HttpServletRequest) servletRequest;
        var httpResponse = (HttpServletResponse) servletResponse;

        String authenticationKey = httpRequest.getHeader("Authorization");
        if (authorizationKey.equals(authenticationKey)){
            filterChain.doFilter(servletRequest, servletResponse);
        }else {
            logger.info("Your authenticationKey does not match");
            httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        }
    }
}
