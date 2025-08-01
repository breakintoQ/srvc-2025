package cn.hit.bizadmincommentnew.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import cn.hit.bizadmincommentnew.entity.Comment;

@Mapper
public interface AdminCommentMapper {
	@Select("SELECT * FROM reviews WHERE id = #{id}")
	public Comment getCommentById(long id);

	@Select("SELECT * FROM reviews")
	public List<Comment> getAllComments();

	@Select("""
			SELECT * FROM reviews WHERE order_entry_id IN (
					SELECT id FROM order_entries WHERE dish_id = #{dishId})
						""")
	public List<Comment> getCommentByDishId(long dishId);

	@Delete("DELETE FROM reviews WHERE id = #{id}")
	public void deleteCommentById(long id);
}
