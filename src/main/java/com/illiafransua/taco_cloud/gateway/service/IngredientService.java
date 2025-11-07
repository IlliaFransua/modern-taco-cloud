package com.illiafransua.taco_cloud.gateway.service;

import com.illiafransua.taco_cloud.gateway.entity.Ingredient;
import com.illiafransua.taco_cloud.gateway.repository.IngredientRepository;
import java.util.List;
import java.util.stream.StreamSupport;
import org.springframework.stereotype.Service;

@Service
public class IngredientService {

  private final IngredientRepository ingredientRepository;

  public IngredientService(IngredientRepository ingredientRepository) {
    this.ingredientRepository = ingredientRepository;
  }

  public List<Ingredient> findAll() {
    Iterable<Ingredient> ingredientIterable = ingredientRepository.findAll();
    return StreamSupport.stream(ingredientIterable.spliterator(), false).toList();
  }

}
