package cn.hit.mcp.client.model;


import lombok.Data;

import java.util.List;

@Data
public class RecommendationResponse {
    private String text;
    private List<Dish> dishes;

}
