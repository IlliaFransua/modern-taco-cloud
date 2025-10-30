package com.illiafransua.taco_cloud.gateway.controller;

import com.illiafransua.taco_cloud.gateway.entity.RegisterForm;
import com.illiafransua.taco_cloud.gateway.entity.User;
import com.illiafransua.taco_cloud.gateway.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
public class RegisterController {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  public RegisterController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
  }

  @ModelAttribute(name = "registerForm")
  public RegisterForm registrationForm() {
    return new RegisterForm();
  }

  @GetMapping
  public String registerForm() {
    return "register-form";
  }

  @PostMapping
  public String processRegistration(
      @ModelAttribute @Valid RegisterForm registrationForm,
      Errors errors) {
    if (errors.hasErrors()) {
      return "register-form";
    }
    User user = registrationForm.toUser(passwordEncoder);
    userRepository.save(user);
    return "redirect:/login";
  }
}
