package cn.hit.consumer.client.model;

import cn.hit.consumer.client.model.Dish;
import lombok.Data;

import java.util.List;

@Data
public class RecommendationResponse {
    private String text;
    private List<Dish> dishes;

}
