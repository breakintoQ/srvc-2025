package cn.hit.bizcustomerordernew.entity;

import lombok.Data;

import java.util.Date;

@Data
public class Dish {
    private Long id;
    private String title;
    private Double dailyPrice;
    private Integer inventory;
    private Date createdAt;
    private Date updatedAt;
}
