package cn.hit.bizadminordernew.entity;

import lombok.Data;

import java.util.Date;

// -- 顾客表
// CREATE TABLE customers (
//                            id SERIAL PRIMARY KEY,
//                            user_id INTEGER NOT NULL UNIQUE REFERENCES users(id) ON DELETE CASCADE,
//                            created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
//                            updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
// );

@Data
public class Customer {
	private Long id;
	private long userId;
	private Date createdAt;
	private Date updatedAt;
}
