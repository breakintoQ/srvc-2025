package cn.hit.bizcustomerordernew.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
public class OrderResponse {
    private Long id;
    private Boolean isPaid;
    private BigDecimal totalPrice;
    private Date createdAt;
    private List<OrderEntryResponse> items;
}
