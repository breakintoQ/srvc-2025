package cn.hit.consumer.client.model;

import lombok.Data;
import java.util.List;

@Data
public class CommentResponse {
    private int averageRanking;
    private List<Comment> reviews;
}
