package com.illiafransua.taco_cloud.gateway.controller;

import com.illiafransua.taco_cloud.gateway.entity.TacoOrder;
import com.illiafransua.taco_cloud.gateway.entity.User;
import com.illiafransua.taco_cloud.gateway.service.OrderService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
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
  @PreAuthorize("isAuthenticated()")
  public String processOrder(
      @ModelAttribute("tacoOrder") @Valid TacoOrder order,
      Errors errors, SessionStatus status,
      @AuthenticationPrincipal @Valid User user) {

    if (errors.hasErrors()) {
      return "order-form";
    }

    orderService.save(order, user);
    log.info("Order submitted: {}", order);

    status.setComplete();
    return "redirect:/";
  }

}
