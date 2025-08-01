package cn.hit.bizadminordernew.dto;

import cn.hit.bizadminordernew.entity.Address;
import cn.hit.bizadminordernew.entity.Customer;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class OrderResponse {
	private Long id;
	private Long customerId;
	private Customer customer;
	private Long addressId;
	private Address address;
	private Boolean isPaid;
	private Integer totalPrice;
	private Date createdAt;
	private Date updatedAt;
	private List<OrderEntryResponse> items;
}
