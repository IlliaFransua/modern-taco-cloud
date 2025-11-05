package com.illiafransua.taco_cloud.gateway.config;

import com.illiafransua.taco_cloud.gateway.entity.Ingredient;
import com.illiafransua.taco_cloud.gateway.entity.Ingredient.Type;
import com.illiafransua.taco_cloud.gateway.entity.Taco;
import com.illiafransua.taco_cloud.gateway.repository.IngredientRepository;
import com.illiafransua.taco_cloud.gateway.repository.TacoRepository;
import com.illiafransua.taco_cloud.gateway.repository.UserRepository;
import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class DataLoader implements ApplicationRunner {

  private final IngredientRepository ingredientRepo;
  private final UserRepository userRepos;
  private final PasswordEncoder encoder;
  private final TacoRepository tacoRepo;

  @Override
  public void run(ApplicationArguments args) throws Exception {
    Ingredient flourTortilla = new Ingredient(
        "FLTO", "Flour Tortilla", Type.WRAP);
    Ingredient cornTortilla = new Ingredient(
        "COTO", "Corn Tortilla", Type.WRAP);
    Ingredient groundBeef = new Ingredient(
        "GRBF", "Ground Beef", Type.PROTEIN);
    Ingredient carnitas = new Ingredient(
        "CARN", "Carnitas", Type.PROTEIN);
    Ingredient tomatoes = new Ingredient(
        "TMTO", "Diced Tomatoes", Type.VEGGIES);
    Ingredient lettuce = new Ingredient(
        "LETC", "Lettuce", Type.VEGGIES);
    Ingredient cheddar = new Ingredient(
        "CHED", "Cheddar", Type.CHEESE);
    Ingredient jack = new Ingredient(
        "JACK", "Monterrey Jack", Type.CHEESE);
    Ingredient salsa = new Ingredient(
        "SLSA", "Salsa", Type.SAUCE);
    Ingredient sourCream = new Ingredient(
        "SRCR", "Sour Cream", Type.SAUCE);
    ingredientRepo.save(flourTortilla);
    ingredientRepo.save(cornTortilla);
    ingredientRepo.save(groundBeef);
    ingredientRepo.save(carnitas);
    ingredientRepo.save(tomatoes);
    ingredientRepo.save(lettuce);
    ingredientRepo.save(cheddar);
    ingredientRepo.save(jack);
    ingredientRepo.save(salsa);
    ingredientRepo.save(sourCream);
    Taco taco1 = new Taco();
    taco1.setName("Carnivore");
    taco1.setIngredients(List.of(
        flourTortilla, groundBeef, carnitas,
        sourCream, salsa, cheddar));
    tacoRepo.save(taco1);
    Taco taco2 = new Taco();
    taco2.setName("Bovine Bounty");
    taco2.setIngredients(List.of(
        cornTortilla, groundBeef, cheddar,
        jack, sourCream));
    tacoRepo.save(taco2);
    Taco taco3 = new Taco();
    taco3.setName("Veg-Out");
    taco3.setIngredients(List.of(
        flourTortilla, cornTortilla, tomatoes,
        lettuce, salsa));
    tacoRepo.save(taco3);
  }
}
