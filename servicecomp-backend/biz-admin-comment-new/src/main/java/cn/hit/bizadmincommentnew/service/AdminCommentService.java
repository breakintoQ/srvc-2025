package cn.hit.bizadmincommentnew.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cn.hit.bizadmincommentnew.entity.Comment;
import cn.hit.bizadmincommentnew.mapper.AdminCommentMapper;

@Service
public class AdminCommentService {
	@Autowired
	private AdminCommentMapper mapper;

	public Comment getCommentById(long id) {
		return mapper.getCommentById(id);
	}

	public void deleteCommentById(long id) {
		mapper.deleteCommentById(id);
	}

	public List<Comment> getAllComments() {
		return mapper.getAllComments();
	}

	public List<Comment> getCommentByDishId(long dishId) {
		return mapper.getCommentByDishId(dishId);
	}
}
