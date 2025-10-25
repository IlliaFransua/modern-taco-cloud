package com.illiafransua.taco_cloud.gateway.repository;

import com.illiafransua.taco_cloud.gateway.data.Ingredient;
import com.illiafransua.taco_cloud.gateway.data.Taco;
import com.illiafransua.taco_cloud.gateway.data.TacoOrder;
import java.sql.Types;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import org.springframework.asm.Type;
import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.PreparedStatementCreatorFactory;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

@Repository
public class JdbcOrderRepository implements OrderRepository {

  private final JdbcOperations jdbcOperations;

  public JdbcOrderRepository(JdbcOperations jdbcOperations) {
    this.jdbcOperations = jdbcOperations;
  }

  @Override
  public TacoOrder saveOrder(TacoOrder tacoOrder) {
    PreparedStatementCreatorFactory preparedStatementCreatorFactory = getOrderPreparedStatementCreatorFactory();

    tacoOrder.setPlacedAt(new Date());
    PreparedStatementCreator preparedStatementCreator = preparedStatementCreatorFactory
        .newPreparedStatementCreator(
            List.of(
                tacoOrder.getDeliveryName(), tacoOrder.getDeliveryStreet(),
                tacoOrder.getDeliveryCity(),
                tacoOrder.getDeliveryState(), tacoOrder.getDeliveryZip(), tacoOrder.getCcNumber(),
                tacoOrder.getCcExpiration(), tacoOrder.getCcCVV(), tacoOrder.getPlacedAt()));

    GeneratedKeyHolder generatedKeyHolder = new GeneratedKeyHolder();
    jdbcOperations.update(preparedStatementCreator, generatedKeyHolder);
    long orderId = Objects.requireNonNull(generatedKeyHolder.getKey()).longValue();
    tacoOrder.setId(orderId);

    List<Taco> orderedTacos = tacoOrder.getTacos();
    int i = 0;
    for (Taco taco : orderedTacos) {
      taco.setId(saveTaco(orderId, ++i, taco));
    }
    return tacoOrder;
  }

  private static PreparedStatementCreatorFactory getOrderPreparedStatementCreatorFactory() {
    PreparedStatementCreatorFactory preparedStatementCreatorFactory = new PreparedStatementCreatorFactory(
        "INSERT INTO Taco_Order "
            + "(delivery_name, delivery_street, delivery_city, "
            + "delivery_state, delivery_zip, cc_number, "
            + "cc_expiration, cc_cvv, placed_at) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)",
        Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
        Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
        Types.VARCHAR, Types.VARCHAR, Types.TIMESTAMP);
    preparedStatementCreatorFactory.setReturnGeneratedKeys(true);
    return preparedStatementCreatorFactory;
  }

  private long saveTaco(long orderId, int tacoIndexInOrder, Taco taco) {
    PreparedStatementCreatorFactory preparedStatementCreatorFactory = getTacoPreparedStatementCreatorFactory();

    PreparedStatementCreator preparedStatementCreator = preparedStatementCreatorFactory
        .newPreparedStatementCreator(
            List.of(taco.getName(), orderId, tacoIndexInOrder, taco.getCreatedAt()));
    GeneratedKeyHolder generatedKeyHolder = new GeneratedKeyHolder();
    jdbcOperations.update(preparedStatementCreator, generatedKeyHolder);
    long tacoId = Objects.requireNonNull(generatedKeyHolder.getKey()).longValue();
    taco.setId(tacoId);

    saveIngredientRefs(tacoId, taco.getIngredients());
    return tacoId;
  }

  private static PreparedStatementCreatorFactory getTacoPreparedStatementCreatorFactory() {
    PreparedStatementCreatorFactory preparedStatementCreatorFactory = new PreparedStatementCreatorFactory(
        "INSERT INTO Taco "
            + "(name, taco_order_id, taco_index_in_order, created_at) "
            + "VALUES (?, ?, ?, ?)",
        Types.VARCHAR, Type.LONG, Type.LONG, Types.TIMESTAMP);
    preparedStatementCreatorFactory.setReturnGeneratedKeys(true);
    return preparedStatementCreatorFactory;
  }

  private void saveIngredientRefs(long tacoId, List<Ingredient> ingredients) {
    for (Ingredient ingredient : ingredients) {
      jdbcOperations.update("INSERT INTO Ingredient_Ref "
          + "(ingredient, taco_id) VALUES (?, ?)", ingredient.getId(), tacoId);
    }
  }
}
