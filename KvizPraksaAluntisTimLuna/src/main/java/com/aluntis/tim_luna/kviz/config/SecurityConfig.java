package com.aluntis.tim_luna.kviz.config;

import com.aluntis.tim_luna.kviz.advices.CustomAccessDeniedHandler;
import com.aluntis.tim_luna.kviz.advices.CustomAuthenticationSuccessHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import javax.sql.DataSource;


@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
    
    private final DataSource dataSource;
    
    public SecurityConfig(DataSource dataSource){
        this.dataSource = dataSource;
    }
    
    @Autowired
    public void configAuthentication(AuthenticationManagerBuilder authenticationManagerBuilder) throws Exception {
        authenticationManagerBuilder.jdbcAuthentication().passwordEncoder(new BCryptPasswordEncoder())
                .dataSource(dataSource)
                .usersByUsernameQuery("SELECT username, password, enabled from users where username=?")
                .authoritiesByUsernameQuery("SELECT username, roles_id FROM users WHERE username = ?");
    }
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorizeRequests ->
                        authorizeRequests
                                .requestMatchers("/sign-in/**").permitAll()
                                .requestMatchers(HttpMethod.GET, "/admin").hasAnyAuthority("1")
                                .requestMatchers(HttpMethod.GET, "/user").hasAnyAuthority("2")
                                .anyRequest().authenticated()
                )
                
                .formLogin(formLogin -> formLogin
                        .successHandler(customAuthenticationSuccessHandler()))
                
                .exceptionHandling(ex -> ex.accessDeniedHandler(new CustomAccessDeniedHandler()))
                .headers(headers -> {
                    headers.frameOptions().sameOrigin();
                })
                
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/sign-in")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                );
        
        
        return http.build();
    }
    
    @Bean
    public AuthenticationSuccessHandler customAuthenticationSuccessHandler() {
        return new CustomAuthenticationSuccessHandler();
    }

}
