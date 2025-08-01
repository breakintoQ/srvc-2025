package cn.hit.consumer.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import cn.hit.consumer.client.model.CommentRequest;
import cn.hit.consumer.client.model.CommentResponse;

@Component
@FeignClient(value = "biz-customer-comment-new")
public interface BizCustomerCommentClient {
	    // 用户提交评价
    @PostMapping("/user/reviews")
    public void submitComment(@RequestBody CommentRequest commentRequest);

    // 用户查看指定菜品的评价列表
    @GetMapping("/user/dishes/{id}/reviews")
    public CommentResponse getDishComments(@PathVariable Long id);
}
