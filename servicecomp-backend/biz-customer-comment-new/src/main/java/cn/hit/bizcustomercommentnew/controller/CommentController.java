package cn.hit.bizcustomercommentnew.controller;

import cn.hit.bizcustomercommentnew.dto.CommentRequest;
import cn.hit.bizcustomercommentnew.dto.CommentResponse;
import cn.hit.bizcustomercommentnew.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class CommentController {

    @Autowired
    private CommentService commentService;

    // 用户提交评价
    @PostMapping("/reviews")
    public void submitComment(@RequestBody CommentRequest commentRequest) {
        commentService.submitComment(commentRequest);
    }

    // 用户查看指定菜品的评价列表
    @GetMapping("/dishes/{id}/reviews")
    public CommentResponse getDishComments(@PathVariable Long id) {
        return commentService.getCommentsByDishId(id);
    }
}
