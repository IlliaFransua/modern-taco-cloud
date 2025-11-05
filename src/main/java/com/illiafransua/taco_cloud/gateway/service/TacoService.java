package com.illiafransua.taco_cloud.gateway.service;

import com.illiafransua.taco_cloud.gateway.entity.Taco;
import com.illiafransua.taco_cloud.gateway.repository.TacoRepository;
import java.util.Optional;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TacoService {

  private final TacoRepository tacoRepository;

  public TacoService(TacoRepository tacoRepository) {
    this.tacoRepository = tacoRepository;
  }

  public Iterable<Taco> findAll(Pageable pageable) {
    return tacoRepository.findAll(pageable).getContent();
  }

  public Optional<Taco> findById(Long id) {
    return tacoRepository.findWithIngredientsById(id);
  }

  public Taco save(Taco taco) {
    return tacoRepository.save(taco);
  }
}
