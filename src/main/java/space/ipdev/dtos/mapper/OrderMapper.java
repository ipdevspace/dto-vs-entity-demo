package space.ipdev.dtos.mapper;

import space.ipdev.dtos.dto.OrderDTO;
import space.ipdev.dtos.model.Order;

public class OrderMapper {
    private OrderMapper(){}

    public static OrderDTO toOrderDTO(Order entity) {
        return OrderDTO.builder()
                .id(entity.getId())
                .total(entity.getTotal())
                .date(entity.getDate().toString())
                .clientName(entity.getClient().getName())
                .build();
    }
}
