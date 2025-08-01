package cn.hit.bizadminordernew.entity;

import lombok.Data;

import java.util.Date;

// -- 订单表
// CREATE TABLE orders (
//                         id SERIAL PRIMARY KEY,
//                         customer_id INTEGER NOT NULL REFERENCES customers(user_id) ON DELETE CASCADE,
//                         is_paid BOOLEAN NOT NULL DEFAULT FALSE,
//                         total_price DECIMAL(10, 2),
//                         created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
//                         updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
// );

@Data
public class Order {
	private Long id;
	private long customerId;
	private long addressId;
	private boolean isPaid;
	private int totalPrice;
	private Date createdAt;
	private Date updatedAt;
}
