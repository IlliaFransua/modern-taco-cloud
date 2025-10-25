package com.illiafransua.taco_cloud.gateway.repository;

import com.illiafransua.taco_cloud.gateway.data.TacoOrder;

public interface OrderRepository {

  TacoOrder saveOrder(TacoOrder tacoOrder);

}
