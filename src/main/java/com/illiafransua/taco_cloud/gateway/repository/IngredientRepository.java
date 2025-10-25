package com.illiafransua.taco_cloud.gateway.repository;

import com.illiafransua.taco_cloud.gateway.data.Ingredient;
import java.util.Optional;

public interface IngredientRepository {

  Iterable<Ingredient> findAll();

  Optional<Ingredient> findById(String id);

  Ingredient saveIngredient(Ingredient ingredient);

}
