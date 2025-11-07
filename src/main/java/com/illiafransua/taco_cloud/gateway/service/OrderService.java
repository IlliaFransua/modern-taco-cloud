package com.illiafransua.taco_cloud.gateway.service;

import com.illiafransua.taco_cloud.gateway.entity.Taco;
import com.illiafransua.taco_cloud.gateway.entity.TacoOrder;
import com.illiafransua.taco_cloud.gateway.entity.User;
import com.illiafransua.taco_cloud.gateway.repository.OrderRepository;
import java.util.NoSuchElementException;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

  private final OrderRepository orderRepository;

  public OrderService(OrderRepository orderRepository) {
    this.orderRepository = orderRepository;
  }

  @PreAuthorize("hasRole('ADMIN')")
  public void deleteAllOrders() {
    orderRepository.deleteAll();
  }

  @PreAuthorize("isAuthenticated()")
  public TacoOrder save(TacoOrder order) {
    return orderRepository.save(order);
  }

  @PreAuthorize("isAuthenticated()")
  public TacoOrder save(TacoOrder order, User user) {
    order.setUser(user);
    return orderRepository.save(order);
  }

  @PostAuthorize("hasRole('ADMIN') || " +
      "returnObject.user.username == authentication.name")
  public TacoOrder getOrder(Long id) {
    return orderRepository.findById(id)
        .orElseThrow(() -> new NoSuchElementException("Order not found with ID: " + id));
  }

  @PreAuthorize("hasRole('USER')")
  public Iterable<Taco> getAllTacosByUser(User user, Pageable pageable) {
    return orderRepository.getAllOrdersByUser(user, pageable).stream()
        .flatMap(tacoOrder -> tacoOrder.getTacos().stream())
        .toList();
  }

  @PreAuthorize("isAuthenticated()")
  public void deleteById(Long id) {
    orderRepository.deleteById(id);
  }

}
