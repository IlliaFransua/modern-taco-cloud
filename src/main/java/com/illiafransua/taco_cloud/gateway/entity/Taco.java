package com.illiafransua.taco_cloud.gateway.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import lombok.Data;

@Data
public class Taco {

  @NotBlank
  @Size(min = 5, message = "Name must be at least 5 characters long")
  private String name;

  private Date createdAt = new Date();

  @NotEmpty(message = "You must choose at least 1 ingredient")
  private List<Ingredient> ingredients = new ArrayList<>();

}
