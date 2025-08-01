package cn.hit.bizadmincommentnew.entity;

import lombok.Data;

import java.util.Date;

// -- 菜品表
// CREATE TABLE dishes (
//                         id SERIAL PRIMARY KEY,
//                         title VARCHAR(100) NOT NULL,
//                         daily_price DECIMAL(10, 2) NOT NULL,
//                         inventory INTEGER NOT NULL DEFAULT 0,
//                         created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
//                         updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
// );

@Data
public class Dish {
	private Long id;
	private String title;
	private Double dailyPrice;
	private Integer inventory;
	private Date createdAt;
	private Date updatedAt;
}
