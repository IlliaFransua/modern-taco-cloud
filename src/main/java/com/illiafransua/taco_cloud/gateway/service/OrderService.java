package com.illiafransua.taco_cloud.gateway.service;

import com.illiafransua.taco_cloud.gateway.entity.TacoOrder;
import com.illiafransua.taco_cloud.gateway.entity.User;
import com.illiafransua.taco_cloud.gateway.repository.OrderRepository;
import java.util.NoSuchElementException;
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

  public TacoOrder save(TacoOrder order, User user) {
    order.setUser(user);
    return orderRepository.save(order);
  }

  @PostAuthorize("hasRole('ADMIN') || " +
      "returnObject.user.username == authentication.name")
  public TacoOrder getOrder(long id) {
    return orderRepository.findById(id)
        .orElseThrow(() -> new NoSuchElementException("Order not found with ID: " + id));
  }

}
