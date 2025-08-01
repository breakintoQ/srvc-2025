package cn.hit.bizcustomerrecommendationnew.dto;

import lombok.Data;
import cn.hit.bizcustomerrecommendationnew.entity.Dish;

import java.util.List;

@Data
public class RecommendationResponse {
    private String text;
    private List<Dish> dishes;

}
