package com.example.firstproject.api;
import com.example.firstproject.repository.ArticleRepository;
import com.example.firstproject.service.ArticleService;

import lombok.extern.slf4j.Slf4j;

import com.example.firstproject.dto.ArticleForm;
import com.example.firstproject.entity.Article;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@Slf4j
@RestController
public class ArticleApiController {
	@Autowired
	private ArticleService articleService;
	//GET
	@GetMapping("/api/articles")
	public List<Article> index() {
		return articleService.index();
	}
	@GetMapping("/api/articles/{id}")
	public Article show(@PathVariable("id") Long id) {
		return articleService.show(id);
	}
	
	@PostMapping("/api/articles")
	public ResponseEntity<Article> create(@RequestBody ArticleForm dto) {
		Article created = articleService.create(dto);
		return (created != null) ?
				ResponseEntity.status(HttpStatus.OK).body(created):
				ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
	}
	
	@PatchMapping("/api/articles/{id}")
	public ResponseEntity<Article> update(@PathVariable("id") Long id, @RequestBody ArticleForm dto) {

		Article target = articleService.update(id, dto);
		return (target != null) ?
				ResponseEntity.status(HttpStatus.OK).body(target):
				ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
		
	}
	
	@DeleteMapping("/api/articles/{id}")
	public ResponseEntity<Article> delete(@PathVariable("id") Long id) {
		Article target = articleService.delete(id);
		return (target != null) ?
				ResponseEntity.status(HttpStatus.OK).build():
				ResponseEntity.status(HttpStatus.BAD_REQUEST).build();

	}
	
	@PostMapping("/api/transaction-test")
	public ResponseEntity<List<Article>> transactionTest(@RequestBody List<ArticleForm> dtos) {
		List<Article> createdList = articleService.createArticles(dtos);
		return (createdList != null) ?
				ResponseEntity.status(HttpStatus.OK).body(createdList):
				ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
	}
}
