package cn.hit.bizcustomerordernew.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {
    private Long customerId;
    private Long addressId;
    private List<OrderEntryRequest> dishes;
}
