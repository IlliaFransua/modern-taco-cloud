package com.illiafransua.taco_cloud.gateway.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.Collection;
import java.util.List;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Data
@Entity
@Table(name = "taco_user")
@NoArgsConstructor(access = AccessLevel.PROTECTED, force = true)
public class User implements UserDetails {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long id;

  private final String username;
  private final String password;
  private final String fullName;
  private final String street;
  private final String city;
  private final String state;
  private final String zip;
  private final String phoneNumber;

  private final String email;
  private final String provider;
  private final String providerId;

  public User(String username, String password, String fullName, String street, String city,
      String state, String zip, String phoneNumber, String email, String provider,
      String providerId) {
    this.username = username;
    this.password = password;
    this.fullName = fullName;
    this.street = street;
    this.city = city;
    this.state = state;
    this.zip = zip;
    this.phoneNumber = phoneNumber;
    this.email = email;
    this.provider = provider;
    this.providerId = providerId;
  }

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return List.of(new SimpleGrantedAuthority("ROLE_USER"));
  }

  @Override
  public String getPassword() {
    return this.password;
  }

  @Override
  public String getUsername() {
    return this.username;
  }

}
