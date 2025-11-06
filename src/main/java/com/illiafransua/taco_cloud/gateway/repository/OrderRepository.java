package com.illiafransua.taco_cloud.gateway.repository;

import com.illiafransua.taco_cloud.gateway.entity.TacoOrder;
import com.illiafransua.taco_cloud.gateway.entity.User;
import jakarta.validation.constraints.NotBlank;
import java.util.Date;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends CrudRepository<TacoOrder, Long> {

  List<TacoOrder> findByDeliveryZip(
      @NotBlank(message = "Delivery zip is required") String deliveryZip);

  List<TacoOrder> readOrdersByDeliveryZipAndPlacedAtBetween(
      @NotBlank(message = "Delivery zip is required") String deliveryZip,
      @NotBlank(message = "Start date is required") Date startDate,
      @NotBlank(message = "End date is required") Date endDate);

  List<TacoOrder> findByDeliveryStreetAndDeliveryCityAllIgnoreCase(
      @NotBlank(message = "Street is required") String deliveryStreet,
      @NotBlank(message = "City is required") String deliveryCity);

  List<TacoOrder> findByDeliveryCityOrderByDeliveryStreet(
      @NotBlank String deliveryCity);

  @Query("SELECT tacoOrder FROM TacoOrder tacoOrder WHERE tacoOrder.deliveryCity = 'Seattle'")
  List<TacoOrder> readOrdersDeliveredToSeattle();

  List<TacoOrder> getAllOrdersByUser(User user, Pageable pageable);
}
