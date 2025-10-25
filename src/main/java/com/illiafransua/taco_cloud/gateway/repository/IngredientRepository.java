package com.illiafransua.taco_cloud.gateway.repository;

import com.illiafransua.taco_cloud.gateway.data.Ingredient;
import org.springframework.data.repository.CrudRepository;

public interface IngredientRepository extends CrudRepository<Ingredient, String> {

}
