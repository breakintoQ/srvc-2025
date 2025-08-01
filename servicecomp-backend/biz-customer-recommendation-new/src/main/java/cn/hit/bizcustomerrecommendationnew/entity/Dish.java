package cn.hit.bizcustomerrecommendationnew.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Date;

@Data
public class Dish {
    private Long id;
    private String title;

    @JsonProperty("daily_price")
    private Double dailyPrice;

    private Integer inventory;

    @JsonProperty("created_at")
    private Date createdAt;

    @JsonProperty("updated_at")
    private Date updatedAt;

}