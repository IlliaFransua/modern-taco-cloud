package com.illiafransua.taco_cloud.gateway.config;

import com.illiafransua.taco_cloud.gateway.entity.Ingredient;
import com.illiafransua.taco_cloud.gateway.entity.Ingredient.Type;
import com.illiafransua.taco_cloud.gateway.repository.IngredientRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class DataLoader implements ApplicationRunner {

  private final IngredientRepository ingredientRepository;

  @Override
  public void run(ApplicationArguments args) throws Exception {
    ingredientRepository.save(new Ingredient("FLTO", "Flour Tortilla", Type.WRAP));
    ingredientRepository.save(new Ingredient("COTO", "Corn Tortilla", Type.WRAP));
    ingredientRepository.save(new Ingredient("GRBF", "Ground Beef", Type.PROTEIN));
    ingredientRepository.save(new Ingredient("CARN", "Carnitas", Type.PROTEIN));
    ingredientRepository.save(new Ingredient("TMTO", "Diced Tomatoes", Type.VEGGIES));
    ingredientRepository.save(new Ingredient("LETC", "Lettuce", Type.VEGGIES));
    ingredientRepository.save(new Ingredient("CHED", "Cheddar", Type.CHEESE));
    ingredientRepository.save(new Ingredient("JACK", "Monterrey Jack", Type.CHEESE));
    ingredientRepository.save(new Ingredient("SLSA", "Salsa", Type.SAUCE));
    ingredientRepository.save(new Ingredient("SRCR", "Sour Cream", Type.SAUCE));
  }
}
