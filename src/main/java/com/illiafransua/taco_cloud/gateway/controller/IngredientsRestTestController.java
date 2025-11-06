package com.illiafransua.taco_cloud.gateway.controller;

import com.illiafransua.taco_cloud.gateway.entity.Ingredient;
import java.util.HashMap;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@Slf4j
@RestController
@RequestMapping("/data-test-controller")
public class IngredientsRestTestController {

  private RestTemplate restTemplate;

  public IngredientsRestTestController(RestTemplate restTemplate) {
    this.restTemplate = restTemplate;
  }

  @GetMapping
  public Ingredient test() {
    String url = "http://localhost:8080/data-api/ingredients/{id}";

    Map<String, String> utlVariables = new HashMap<>();
    utlVariables.put("id", "FLTO");

    Ingredient ingredient = new Ingredient();
    HttpEntity<Ingredient> responseEntity = new HttpEntity<>(ingredient);

    restTemplate.exchange(
        url,
        HttpMethod.GET,
        responseEntity,
        Ingredient.class,
        utlVariables);

    log.info("Fetched time: {}", responseEntity.getHeaders().getDate());
    return responseEntity.getBody();
  }
}
