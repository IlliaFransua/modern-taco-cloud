package com.illiafransua.taco_cloud.gateway.service;

import java.util.Map;
import java.util.Optional;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
public class CustomOAuth2UserService implements OAuth2UserService<OAuth2UserRequest, OAuth2User> {

  private final UserService userService;

  public CustomOAuth2UserService(UserService userService) {
    this.userService = userService;
  }

  @Override
  public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
    OAuth2UserService<OAuth2UserRequest, OAuth2User> delegate = new DefaultOAuth2UserService();
    OAuth2User oAuth2User = delegate.loadUser(userRequest);

    String registrationId = userRequest.getClientRegistration().getRegistrationId();
    String userNameAttributeName = userRequest.getClientRegistration().getProviderDetails()
        .getUserInfoEndpoint().getUserNameAttributeName();

    Map<String, Object> attributes = oAuth2User.getAttributes();
    String email = getRequiredAttribute(attributes, "email");
    String username = getOptionalAttribute(attributes, "username");
    String providerId = getRequiredAttribute(attributes, userNameAttributeName);

    return userService.authorizeOAuth2User(attributes, registrationId, providerId, username, email);
  }

  private String getRequiredAttribute(Map<String, Object> attributes, String key) {
    return Optional.ofNullable(attributes.get(key))
        .map(String.class::cast)
        .orElseThrow(() -> new OAuth2AuthenticationException(
            "Required attribute '" + key + "' not provided by provider"));
  }

  private String getOptionalAttribute(Map<String, Object> attributes, String key) {
    return Optional.ofNullable(attributes.get(key))
        .map(String.class::cast)
        .orElse(null);
  }
}
