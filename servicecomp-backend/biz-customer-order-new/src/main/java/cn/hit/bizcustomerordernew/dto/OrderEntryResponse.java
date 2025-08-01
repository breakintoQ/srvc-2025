package cn.hit.bizcustomerordernew.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderEntryResponse {
    private Long orderEntryId;
    private String dishTitle;
    private int quantity;
    private BigDecimal price;
}
