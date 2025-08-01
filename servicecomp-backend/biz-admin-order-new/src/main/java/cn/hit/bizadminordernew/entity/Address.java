package cn.hit.bizadminordernew.entity;

import lombok.Data;

import java.util.Date;

// -- 地址表
// CREATE TABLE addresses (
//                            id SERIAL PRIMARY KEY,
//                            customer_id INTEGER NOT NULL REFERENCES customers(user_id) ON DELETE CASCADE,
//                            recipient_name VARCHAR(50) NOT NULL,
//                            detailed_address TEXT NOT NULL,
//                            phone VARCHAR(20) NOT NULL,
//                            created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
//                            updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
// );

@Data
public class Address {
	private Long id;
	private long customerId;
	private String recipientName;
	private String phone;
	private String detailedAddress;
	private Date createdAt;
	private Date updatedAt;
}
