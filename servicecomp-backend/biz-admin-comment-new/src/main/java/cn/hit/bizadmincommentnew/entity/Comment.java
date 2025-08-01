package cn.hit.bizadmincommentnew.entity;

import lombok.Data;

import java.util.Date;

// -- 评论表
// CREATE TABLE reviews (
//                          id SERIAL PRIMARY KEY,
//                          order_entry_id INTEGER NOT NULL REFERENCES order_entries(id) ON DELETE CASCADE,
//                          rating INTEGER NOT NULL CHECK (rating BETWEEN 1 AND 5),
//                          comment TEXT,
//                          created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
//                          updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
// );

@Data
public class Comment {
	private Long id;
	private long orderEntryId;
	private int rating;
	private String comment;
	private Date createdAt;
	private Date updatedAt;
}
