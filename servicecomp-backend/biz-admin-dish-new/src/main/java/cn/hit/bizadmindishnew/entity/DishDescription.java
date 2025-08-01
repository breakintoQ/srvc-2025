package cn.hit.bizadmindishnew.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DishDescription {
    private Long id;
    private Long dishId;
    private String description;
    private String flavor;
    private Boolean isVegetarian;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}