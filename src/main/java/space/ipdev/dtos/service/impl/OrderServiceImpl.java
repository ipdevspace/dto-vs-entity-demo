package space.ipdev.dtos.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import space.ipdev.dtos.dto.OrderDTO;
import space.ipdev.dtos.mapper.OrderMapper;
import space.ipdev.dtos.model.Order;
import space.ipdev.dtos.repository.OrderRepository;
import space.ipdev.dtos.service.OrderService;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;

    @Override
    public List<Order> getOrdersAll() {
        return orderRepository.findAll();
    }

    @Override
    public List<OrderDTO> getOrdersDtoAll() {
        return orderRepository.findAll().stream().map(OrderMapper::toOrderDTO).toList();
    }
}
