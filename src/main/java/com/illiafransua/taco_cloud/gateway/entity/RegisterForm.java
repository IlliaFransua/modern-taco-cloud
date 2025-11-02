package com.illiafransua.taco_cloud.gateway.entity;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.security.crypto.password.PasswordEncoder;

@Data
public class RegisterForm {

  @NotBlank
  private String username;
  @NotBlank
  private String password;
  @NotBlank
  private String fullName;
  @NotBlank
  private String street;
  @NotBlank
  private String city;
  @NotBlank
  private String state;
  @NotBlank
  private String zip;
  @NotBlank
  private String phoneNumber;

  public User toUser(PasswordEncoder encoder) {
    return new User(username, encoder.encode(password),
        fullName, street, city, state, zip, phoneNumber,
        null, null, null, null);
  }

}
