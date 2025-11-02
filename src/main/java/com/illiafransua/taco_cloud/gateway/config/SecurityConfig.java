package com.illiafransua.taco_cloud.gateway.config;

import com.illiafransua.taco_cloud.gateway.repository.UserRepository;
import com.illiafransua.taco_cloud.gateway.service.CustomOAuth2UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer.FrameOptionsConfig;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

  private final CustomOAuth2UserService customOAuth2UserService;

  public SecurityConfig(CustomOAuth2UserService customOAuth2UserService) {
    this.customOAuth2UserService = customOAuth2UserService;
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  public UserDetailsService userDetailsService(UserRepository userRepository) {
    return username -> userRepository.findByUsername(username)
        .orElseThrow(() -> new UsernameNotFoundException("User '" + username + "' not found"));
  }

  // TODO: Remove H2 dependency and related security configuration before production deployment
  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    return http
        .csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**"))
        .headers(headers -> headers.frameOptions(FrameOptionsConfig::sameOrigin))

        .authorizeHttpRequests(request -> request
            .requestMatchers("/design", "/orders/**").hasRole("USER")
            .requestMatchers("/h2-console/**", "/error").permitAll()
            .requestMatchers("/", "/register", "/login", "/style/**",
                "/image/**", "/script/**").permitAll()
            .anyRequest().authenticated()
        )

        .oauth2Login(oauth2 -> oauth2
            .loginPage("/login")
            .userInfoEndpoint(endpoint ->
                endpoint.userService(customOAuth2UserService))
            .defaultSuccessUrl("/")
        )

        .formLogin(form -> form
            .loginPage("/login")
            .defaultSuccessUrl("/")
        )

        .logout(logout -> logout
            .logoutSuccessUrl("/")
            .permitAll()
        )

        .build();
  }
}
