package cn.hit.mcp.client.model;

import lombok.Data;

@Data
public class OrderEntryRequest {
    private Long dishId;
    private Integer quantity;
}
