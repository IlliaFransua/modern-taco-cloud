package com.illiafransua.taco_cloud.gateway.repository;

import com.illiafransua.taco_cloud.gateway.entity.Taco;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TacoRepository extends CrudRepository<Taco, Long> {

  @EntityGraph(attributePaths = {"ingredients"})
  Page<Taco> findAll(Pageable pageable);

  @EntityGraph(attributePaths = {"ingredients"})
  Optional<Taco> findWithIngredientsById(Long id);
}


