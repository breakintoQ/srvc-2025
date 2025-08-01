package cn.hit.bizcustomercommentnew.mapper;

import cn.hit.bizcustomercommentnew.entity.Comment;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CommentMapper {

    @Insert("INSERT INTO reviews (order_entry_id, rating, comment) " +
            "VALUES (#{orderEntryId}, #{rating}, #{comment})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insertComment(Comment comment);


    @Select("""
    SELECT r.* FROM reviews r
    JOIN order_entries oe ON r.order_entry_id = oe.id
    WHERE oe.dish_id = #{dishId}
    ORDER BY r.created_at DESC
""")
    List<Comment> selectCommentsByDishId(@Param("dishId") Long dishId);
}
