package cn.hit.mcp.client;

import java.util.List;

import cn.hit.mcp.client.model.AIRequest;
import cn.hit.mcp.client.model.Dish;
import cn.hit.mcp.client.model.RecommendationResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@Component
@FeignClient(value = "biz-customer-recommendation-new")
public interface BizCustomerRecommendationClient {
	@PostMapping("/user/recommendations")
    public List<Dish> fetchJson(@RequestBody AIRequest query);

    @PostMapping("/user/recommendations/ask")
    public RecommendationResponse askQwen(@RequestBody AIRequest query) throws Exception;

}
