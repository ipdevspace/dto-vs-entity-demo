package space.ipdev.dtos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import space.ipdev.dtos.dto.OrderDTO;
import space.ipdev.dtos.model.Order;
import space.ipdev.dtos.service.OrderService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService service;

    // Devuelve la entidad completa para mostrar el exceso de datos
    @GetMapping("/full")
    public List<Order> getOrdersFull() {
        return service.getOrdersAll();
    }

    // Devuelve un DTO con solo los campos necesarios para el listado
    @GetMapping("/dto")
    public List<OrderDTO> getOrdersDto() {
    return service.getOrdersDtoAll();
    }
}
