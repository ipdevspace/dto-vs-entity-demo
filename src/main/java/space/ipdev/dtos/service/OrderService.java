package space.ipdev.dtos.service;

import space.ipdev.dtos.dto.OrderDTO;
import space.ipdev.dtos.model.Order;

import java.util.List;

public interface OrderService {
    List<Order> getOrdersAll();
    List<OrderDTO> getOrdersDtoAll();
}
