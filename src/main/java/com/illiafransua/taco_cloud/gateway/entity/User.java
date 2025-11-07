package com.illiafransua.taco_cloud.gateway.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;

@Data
@Entity
@Table(name = "taco_user")
@NoArgsConstructor(access = AccessLevel.PROTECTED, force = true)
public class User implements OAuth2User, UserDetails {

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

  @Transient
  private Map<String, Object> attributes;

  public User(String username, String password, String fullName, String street, String city,
      String state, String zip, String phoneNumber, String email, String provider,
      String providerId, Map<String, Object> attributes) {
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
    this.attributes = attributes;
  }

  @Override
  public Map<String, Object> getAttributes() {
    return (this.attributes == null) ? Map.of() : this.attributes;
  }

  @Override
  public String getName() {
    // TODO: OAuth2 doesn't have username
    if (this.username != null && !this.username.isEmpty()) {
      return this.username;
    }
    return this.email;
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
    if (this.username != null && !this.username.isEmpty()) {
      return this.username;
    }
    return this.email;
  }

}
