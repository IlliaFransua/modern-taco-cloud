package com.illiafransua.taco_cloud.gateway.controller;

import com.illiafransua.taco_cloud.gateway.entity.TacoOrder;
import com.illiafransua.taco_cloud.gateway.entity.User;
import com.illiafransua.taco_cloud.gateway.service.OrderService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

@Slf4j
@Controller
@RequestMapping("/orders")
@SessionAttributes("tacoOrder")
public class OrderController {

  private final OrderService orderService;

  public OrderController(OrderService orderService) {
    this.orderService = orderService;
  }

  @ModelAttribute("tacoOrder")
  public TacoOrder order() {
    return new TacoOrder();
  }

  @GetMapping("/current")
  public String showOrderForm(
      @ModelAttribute("tacoOrder") TacoOrder order) {
    return "order-form";
  }

  @PostMapping
  public String processOrder(
      @ModelAttribute("tacoOrder") @Valid TacoOrder order,
      Errors errors, SessionStatus status,
      @AuthenticationPrincipal User user) {

    if (errors.hasErrors()) {
      return "order-form";
    }

    orderService.save(order, user);
    log.info("Order submitted: {}", order);

    status.setComplete();
    return "redirect:/";
  }

  @PutMapping(path = "/{orderId}", consumes = "application/json")
  public TacoOrder updateOrder(
      @PathVariable Long orderId, @RequestBody TacoOrder order) {
    order.setId(orderId);
    return orderService.save(order);
  }

  @PatchMapping(path = "/{orderId}", consumes = "application/json")
  public TacoOrder partiallyUpdateOrder(
      @PathVariable Long orderId, @RequestBody TacoOrder patch) {
    TacoOrder order = orderService.getOrder(orderId);
    if (patch.getDeliveryName() != null) {
      order.setDeliveryName(patch.getDeliveryName());
    }
    if (patch.getDeliveryStreet() != null) {
      order.setDeliveryName(patch.getDeliveryStreet());
    }
    if (patch.getDeliveryCity() != null) {
      order.setDeliveryName(patch.getDeliveryCity());
    }
    if (patch.getDeliveryState() != null) {
      order.setDeliveryName(patch.getDeliveryState());
    }
    if (patch.getDeliveryZip() != null) {
      order.setDeliveryName(patch.getDeliveryZip());
    }
    if (patch.getCcNumber() != null) {
      order.setDeliveryName(patch.getCcNumber());
    }
    if (patch.getCcExpiration() != null) {
      order.setDeliveryName(patch.getCcExpiration());
    }
    if (patch.getCcCVV() != null) {
      order.setDeliveryName(patch.getCcCVV());
    }
    return orderService.save(order);
  }

  @DeleteMapping("/{orderId}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long orderId) {
    orderService.deleteById(orderId);
  }

}
