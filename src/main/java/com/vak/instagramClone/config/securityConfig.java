package com.vak.instagramClone.config;
import com.vak.instagramClone.service.customUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
@EnableWebSecurity
public class securityConfig {
  private final customUserDetailsService userDetailsService;
  public securityConfig(customUserDetailsService userDetailsService) {
  this.userDetailsService = userDetailsService;
  }
  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
  http
    .authorizeHttpRequests(auth -> auth
      .requestMatchers("/login", "/register", "/css/**", "/js/**", "/images/**").permitAll()
      .anyRequest().authenticated()
    )
    .formLogin(form -> form
      .loginPage("/login")
      .defaultSuccessUrl("/", true)
      .failureUrl("/login?error=true")
      .permitAll()
    )
    .logout(logout -> logout
      .logoutUrl("/logout")
      .logoutSuccessUrl("/login?logout=true")
      .permitAll()
    )
    .rememberMe(remember -> remember
      .key("instagramCloneSecretKey")
      .tokenValiditySeconds(86400)
    )
    .userDetailsService(userDetailsService);
  return http.build();
  }
  @Bean
  public PasswordEncoder passwordEncoder() {
  return new BCryptPasswordEncoder();
  }
  @Bean
  public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
  return config.getAuthenticationManager();
  }
}