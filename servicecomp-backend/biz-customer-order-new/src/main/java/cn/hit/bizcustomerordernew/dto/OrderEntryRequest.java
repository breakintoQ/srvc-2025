package cn.hit.bizcustomerordernew.dto;

import lombok.Data;

@Data
public class OrderEntryRequest {
    private Long dishId;
    private Integer quantity;
}
