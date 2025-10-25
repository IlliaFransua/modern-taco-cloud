package com.illiafransua.taco_cloud.gateway.data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import java.util.Date;
import java.util.List;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table
public class Taco {

  @Id
  private Long id;

  private Date createdAt = new Date();

  @NotBlank
  @Size(min = 5, message = "Name must be at least 5 characters long")
  private String name;

  @NotEmpty(message = "You must choose at least 1 ingredient")
  private List<Ingredient> ingredients;

}
