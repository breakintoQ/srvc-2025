package cn.hit.bizcustomerrecommendationnew.dto;

import lombok.Data;

import java.util.List;

@Data
public class RecommendationRequest {
        private String flavor;
        private Boolean isVegetarian;
        private List<String> keywords;
}
