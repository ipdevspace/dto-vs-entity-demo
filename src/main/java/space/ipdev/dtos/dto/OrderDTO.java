package space.ipdev.dtos.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
public class OrderDTO {
    private Long id;
    private BigDecimal total;
    private String clientName;
    private String date;
}