package cn.hit.bizcustomerordernew.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class Order {
    private Long id;
    private Long customerId;
    private Long addressId;
    private Boolean isPaid;
    private BigDecimal totalPrice;
    private Date createdAt;
    private Date updatedAt;
}
