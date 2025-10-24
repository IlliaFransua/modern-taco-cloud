package com.illiafransua.taco_cloud.gateway.controller;

import com.illiafransua.taco_cloud.gateway.data.TacoOrder;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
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
      Errors errors,
      SessionStatus status) {
    if (errors.hasErrors()) {
      return "order-form";
    }
    log.info("Order submitted: {}", order);
    status.setComplete();
    return "redirect:/";
  }

}
