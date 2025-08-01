package cn.hit.consumer.client.model;

import lombok.Data;

@Data
public class OrderEntryRequest {
    private Long dishId;
    private Integer quantity;
}
