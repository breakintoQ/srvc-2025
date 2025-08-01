package cn.hit.consumer.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import cn.hit.consumer.client.model.RecommendationResponse;

import cn.hit.consumer.client.model.AIRequest;
import cn.hit.consumer.client.model.Dish;

@Component
@FeignClient(value = "biz-customer-recommendation-new")
public interface BizCustomerRecommendationClient {
	@PostMapping("/user/recommendations")
    public List<Dish> fetchJson(@RequestBody AIRequest query);

    @PostMapping("/user/recommendations/ask")
    public RecommendationResponse askQwen(@RequestBody AIRequest query) throws Exception;

}
