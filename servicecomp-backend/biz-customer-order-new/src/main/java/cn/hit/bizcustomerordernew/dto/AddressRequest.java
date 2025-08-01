package cn.hit.bizcustomerordernew.dto;

import lombok.Data;

@Data
public class AddressRequest {
    private Long customerId;
    private String recipientName;
    private String detailedAddress;
    private String phone;
}
