package org.hbdev.daos;

import org.hbdev.models.Order;
import java.util.List;

public interface OrderDao extends CrudDao<Order, Integer> {
    List<Order> findByClientId(Integer clientId);

    List<Order> findByProductId(Integer productId);
}
