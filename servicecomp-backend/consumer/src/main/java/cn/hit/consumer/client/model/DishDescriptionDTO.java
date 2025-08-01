package cn.hit.consumer.client.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DishDescriptionDTO {
    private Long id;
    private String title;
    private BigDecimal dailyPrice;
    private Integer inventory;
    private String description;
    private String flavor;
    private Boolean isVegetarian;
}