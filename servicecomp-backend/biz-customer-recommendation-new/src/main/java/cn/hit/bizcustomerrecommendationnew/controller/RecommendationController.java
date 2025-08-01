package cn.hit.bizcustomerrecommendationnew.controller;

import cn.hit.bizcustomerrecommendationnew.dto.AIRequest;
import cn.hit.bizcustomerrecommendationnew.dto.RecommendationRequest;
import cn.hit.bizcustomerrecommendationnew.entity.Dish;
import cn.hit.bizcustomerrecommendationnew.dto.RecommendationResponse;
import cn.hit.bizcustomerrecommendationnew.service.RecommendationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
public class RecommendationController {

    private final RecommendationService recommendationService;

    public  RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    @PostMapping("/recommendations")
    public List<Dish> fetchJson(@RequestBody AIRequest query){
        String recommendationRequestString = null;
        try {
            recommendationRequestString =ask(query.getUserPrompt());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        ObjectMapper objectMapper = new ObjectMapper();
        RecommendationRequest recommendationRequest;
        try {
            recommendationRequest = objectMapper.readValue(recommendationRequestString, RecommendationRequest.class);
        } catch (Exception e) {
            throw new RuntimeException("JSON 转换失败: " + e.getMessage(), e);
        }

        return recommendationService.fetchDishes(recommendationRequest);


    }
    public String ask(String query) throws Exception {
        return recommendationService.chatWithQwen(query);
    }

    @PostMapping("/recommendations/ask")
    public RecommendationResponse askQwen(@RequestBody AIRequest query) throws Exception {
        return recommendationService.generateTextWithDify(query.getUserPrompt());

    }


}
