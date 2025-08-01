package cn.hit.bizcustomercommentnew.entity;

import lombok.Data;

import java.util.Date;

@Data
public class Comment {
    private Long id;
    private Long orderEntryId;
    private String comment;
    private Integer rating;
    private Date createdAt;
    private Date updatedAt;
}
