package cn.hit.bizcustomercommentnew.service;


import cn.hit.bizcustomercommentnew.dto.CommentRequest;
import cn.hit.bizcustomercommentnew.dto.CommentResponse;
import cn.hit.bizcustomercommentnew.entity.Comment;
import cn.hit.bizcustomercommentnew.mapper.CommentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    @Autowired
    private CommentMapper commentMapper;

    public void submitComment(CommentRequest commentRequest) {
        Comment comment = new Comment();
        comment.setOrderEntryId(commentRequest.getOrderEntryId());
        comment.setRating(commentRequest.getRating());
        comment.setComment(commentRequest.getComment());
        commentMapper.insertComment(comment);
    }

    public CommentResponse getCommentsByDishId(Long DishId) {
        List<Comment> comments = commentMapper.selectCommentsByDishId(DishId);
        CommentResponse response = new CommentResponse();
        response.setReviews(comments);
        int totalRating = 0;
        for (Comment comment : comments) {
            totalRating += comment.getRating();
        }
        response.setAverageRanking(totalRating / comments.size());
        return response;
    }
}
