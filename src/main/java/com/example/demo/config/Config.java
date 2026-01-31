package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

@Configuration
public class Config {
    private final StaticKeyAuthenticationFilter filter;

    private CustomAuthenticationProvider authenticationProvider;
    public Config(StaticKeyAuthenticationFilter filter, CustomAuthenticationProvider authenticationProvider){
        this.filter = filter;
        this.authenticationProvider =  authenticationProvider;
    }

    @Bean
    SecurityFilterChain configure(HttpSecurity http) throws Exception{
        //adding filters to the chain
      return http
              .addFilterBefore(new RequestValidationFilter(), BasicAuthenticationFilter.class)
              .addFilterAfter(new AuthenticationLoggingFilter(), BasicAuthenticationFilter.class)
              .addFilterAt(filter, BasicAuthenticationFilter.class)

//               .authenticationProvider(authenticationProvider)
               .authorizeHttpRequests(c -> c.requestMatchers("/admin").hasAuthority("admin"))
               .authorizeHttpRequests(
                       c -> c.anyRequest().permitAll())
               .build();
    }

    @Bean
    UserDetailsService userDetailsService(){
        var user =  User.withUsername("john")
                .password("john")
                .authorities("read")
                .build();
        var user2 = User.withUsername("Kojo")
                .password("kojo")
                .authorities("admin")
                .build();
        return new InMemoryUserDetailsManager(user2, user);
    }

    @Bean
    PasswordEncoder passwordEncoder(){
        return NoOpPasswordEncoder.getInstance();
    }
}
