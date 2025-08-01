package cn.hit.bizcustomercommentnew.dto;

import cn.hit.bizcustomercommentnew.entity.Comment;
import lombok.Data;

import java.util.List;

@Data
public class CommentResponse {
    private int averageRanking;
    private List<Comment> reviews;
}
