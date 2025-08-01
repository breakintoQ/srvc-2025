package cn.hit.bizadmincommentnew.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cn.hit.bizadmincommentnew.entity.Comment;
import cn.hit.bizadmincommentnew.service.AdminCommentService;

@CrossOrigin
@RestController
@RequestMapping("/admin/comment")
public class AdminCommentController {
	@Autowired private AdminCommentService service;

	@GetMapping("/{id}")
	public ResponseEntity<?> getCommentById(@PathVariable Long id) {
		Comment comment = service.getCommentById(id);
		if (comment != null) {
			return ResponseEntity.ok(comment);
		} else {
			return ResponseEntity.status(404).body("Comment not found");
		}
	}

	@GetMapping("/all")
	public ResponseEntity<?> getAllComments() {
		List<Comment> comments = service.getAllComments();
		return ResponseEntity.ok(comments);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteCommentById(@PathVariable Long id) {
		service.deleteCommentById(id);
		return ResponseEntity.status(204).build();
	}

	@GetMapping("/dish/{dishId}")
	public ResponseEntity<?> getCommentByDishId(@PathVariable Long dishId) {
		List<Comment> comments = service.getCommentByDishId(dishId);
		return ResponseEntity.ok(comments);
	}
}
