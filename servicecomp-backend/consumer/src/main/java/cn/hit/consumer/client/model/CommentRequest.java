package cn.hit.consumer.client.model;

import lombok.Data;

@Data
public class CommentRequest {
    private Long orderEntryId;
    private String comment;
    private Integer rating;

    public Comment toComment() {
        Comment commentEntity = new Comment();
        commentEntity.setOrderEntryId(orderEntryId);
        commentEntity.setComment(comment);
        commentEntity.setRating(rating);
        return commentEntity;
    }
}
