package cn.hit.consumer.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import cn.hit.consumer.client.model.Comment;

@FeignClient(name = "biz-admin-comment-new")
public interface BizAdminCommentClient {
    
    @GetMapping("/admin/comment/{id}")
    Comment getCommentById(@PathVariable Long id);
    
    @GetMapping("/admin/comment/all")
    List<Comment> getAllComments();
    
    @DeleteMapping("/admin/comment/{id}")
    void deleteCommentById(@PathVariable Long id);
    
    @GetMapping("/admin/comment/dish/{dishId}")
    List<Comment> getCommentByDishId(@PathVariable Long dishId);
} 