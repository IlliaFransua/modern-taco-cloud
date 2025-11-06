package com.illiafransua.taco_cloud.gateway.repository;

import com.illiafransua.taco_cloud.gateway.entity.Ingredient;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IngredientRepository extends CrudRepository<Ingredient, String> {

}
