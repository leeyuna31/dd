package com.example.firstproject.api;

import com.example.firstproject.entity.Comment;
import com.example.firstproject.service.CommentService;
import com.example.firstproject.dto.CommentForm;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class CommentApiController {
	@Autowired
	private CommentService commentService;
	
	@GetMapping("/api/articles/{articeId}/comments")
	public ResponseEntity<List<CommentForm>> index(@PathVariable("articleId") Long articleId) {
		List<CommentForm> dtos = commentService.comments(articleId);
		return ResponseEntity.status(HttpStatus.OK).body(dtos);
	}
//	
	@PostMapping("/api/articles/{articleId}/comments")
	public ResponseEntity<CommentForm> create(@PathVariable("articleId") Long articleId, @RequestBody CommentForm dto) {
		CommentForm createddto =  commentService.create(articleId, dto);
		return ResponseEntity.status(HttpStatus.OK).body(createddto);
	}
	
	@PatchMapping("/api/comments/{id}")
	public ResponseEntity<CommentForm> update(@PathVariable("id") Long id,@RequestBody CommentForm dto) {
		CommentForm updated = commentService.update(id, dto);
		return ResponseEntity.status(HttpStatus.OK).body(updated);
	}
	
	@DeleteMapping("/api/comments/{id}")
	public ResponseEntity<CommentForm> delete(@PathVariable("id") Long id) {
		CommentForm deleted = commentService.delete(id);
		return ResponseEntity.status(HttpStatus.OK).body(deleted);
	}
	
}
