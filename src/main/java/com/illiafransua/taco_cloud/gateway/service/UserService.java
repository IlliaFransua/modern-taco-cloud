package com.illiafransua.taco_cloud.gateway.service;

import com.illiafransua.taco_cloud.gateway.entity.RegisterForm;
import com.illiafransua.taco_cloud.gateway.entity.User;
import com.illiafransua.taco_cloud.gateway.exception.DuplicateUserException;
import com.illiafransua.taco_cloud.gateway.repository.UserRepository;
import jakarta.transaction.Transactional;
import java.util.Map;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
  }

  @Transactional
  public void registerNewUser(RegisterForm registerForm) {
    userRepository.findByUsername(registerForm.getUsername()).ifPresent(user -> {
      throw new DuplicateUserException("Username", registerForm.getUsername());
    });

    // TODO: add email to register form so we can check it also here

    User user = registerForm.toUser(passwordEncoder);
    userRepository.save(user);
  }

  @Transactional
  public User authorizeOAuth2User(Map<String, Object> attributes, String provider,
      String providerId, String username,
      String email) {
    return userRepository.findByEmail(email).orElseGet(() -> {
      User user = new User(username, null, null, null, null, null,
          null, null, email, provider, providerId, attributes);
      userRepository.save(user);
      return user;
    });
  }
}
