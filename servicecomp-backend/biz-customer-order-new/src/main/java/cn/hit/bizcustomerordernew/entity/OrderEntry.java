package cn.hit.bizcustomerordernew.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class OrderEntry {
    private Long id;
    private Long orderId;
    private Long dishId;
    private Integer quantity;
    private BigDecimal price;
    private Date createdAt;
    private Date updatedAt;
}
