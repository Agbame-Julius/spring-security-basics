package com.example.demo.config;

//import com.example.demo.component.CustomerAuthenticationProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.security.web.csrf.CsrfFilter;

@Configuration
public class Config {
    private final StaticKeyAuthenticationFilter filter;

//    private final CustomerAuthenticationProvider authenticationProvider;
    public Config(StaticKeyAuthenticationFilter filter){
        this.filter = filter;

    }

    @Bean
    SecurityFilterChain configure(HttpSecurity http) throws Exception{
        //adding filters to the chain
      return http
              .httpBasic(Customizer.withDefaults())
              .addFilterAfter(new CsrfTokenLogger(), CsrfFilter.class)
               .authorizeHttpRequests(c -> c.requestMatchers("/admin").hasAuthority("admin"))
              .authorizeHttpRequests(request -> request.requestMatchers("/hello").hasAuthority("read"))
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
