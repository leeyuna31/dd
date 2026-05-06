package com.example.firstproject.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.firstproject.dto.CommentForm;
import com.example.firstproject.entity.Comment;
import com.example.firstproject.entity.Article;
import com.example.firstproject.repository.ArticleRepository;
import com.example.firstproject.repository.CommentRepository;

import ch.qos.logback.core.joran.conditional.IfAction;

@Service
public class CommentService {
	@Autowired
	private CommentRepository commentRepository;
	@Autowired
	private ArticleRepository articleRepository;
	
	public List<CommentForm> comments(Long articleId) {
		// TODO Auto-generated method stub
		return commentRepository.findByArticleId(articleId)
				.stream()
				.map(comment -> CommentForm.createCommentForm(comment))
				.collect(Collectors.toList());
	}

	@Transactional
	public CommentForm create(Long articleId, CommentForm dto) {
		// TODO Auto-generated method stub
		Article article = articleRepository.findById(articleId)
				.orElseThrow(()->new IllegalArgumentException("댓글 생성 실패"+
		"대상 게시글이 없습니다"));
		Comment comment = Comment.createComment(dto, article);
		Comment created = commentRepository.save(comment);
		return CommentForm.createCommentForm(created);
	}

	@Transactional
	public CommentForm update(Long id, CommentForm dto) {
		// TODO Auto-generated method stub
		Comment comment = commentRepository.findById(id).
				orElseThrow(()->new IllegalArgumentException("댓글 수정 실패" +
		"대상 댓글이 없습니다."));
		comment.patch(dto);
		Comment updated = commentRepository.save(comment);
		return CommentForm.createCommentForm(updated);
	}

	@Transactional
	public CommentForm delete(Long id) {
		// TODO Auto-generated method stub
		Comment target = commentRepository.findById(id)
				.orElseThrow(()-> new IllegalArgumentException("댓글 삭제 실패"+
		"해당 댓글이 없습니다"));
		commentRepository.delete(target);
		return CommentForm.createCommentForm(target);
	}







}
