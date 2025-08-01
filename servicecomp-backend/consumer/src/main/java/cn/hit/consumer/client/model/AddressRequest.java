package cn.hit.consumer.client.model;

import lombok.Data;

@Data
public class AddressRequest {
    private Long customerId;
    private String recipientName;
    private String detailedAddress;
    private String phone;
}
