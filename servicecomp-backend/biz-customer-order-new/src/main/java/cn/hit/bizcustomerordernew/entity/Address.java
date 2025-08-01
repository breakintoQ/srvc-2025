package cn.hit.bizcustomerordernew.entity;

import lombok.Data;

import java.util.Date;

@Data
public class Address {
    private Long id;
    private Long customerId;
    private String recipientName;
    private String detailedAddress;
    private String phone;
    private Date createdAt;
    private Date updatedAt;
}
