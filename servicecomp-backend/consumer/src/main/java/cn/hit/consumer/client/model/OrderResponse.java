package cn.hit.consumer.client.model;

import lombok.Data;
import java.util.List;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class OrderResponse {
    private Long id;
    private Boolean isPaid;
    private BigDecimal totalPrice;
    private Date createdAt;
    private List<OrderEntryResponse> items;
}
