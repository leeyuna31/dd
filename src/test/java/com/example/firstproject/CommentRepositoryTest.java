package com.example.firstproject;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;

import com.example.firstproject.entity.Comment;
import com.example.firstproject.entity.Article;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.firstproject.repository.CommentRepository;

@DataJpaTest
public class CommentRepositoryTest {
	@Autowired
	CommentRepository commentRepository;
	
	@Test
	@DisplayName("특정 게시글의 모든 댓글 조회")
	void findByArticleId() {
		Long articleId = 4L;
		
		Article article = new Article(4L, "당신의 인생 영화는?", "댓글 고고고");
		Comment a = new Comment(1L, article, "Park", "굿 윌 헌팅");
		Comment b = new Comment(2L, article,"Kim", "아이 엠 샘" );
		Comment c = new Comment(3L, article, "Choi", "쇼생크 탈출");
		List<Comment> expected = Arrays.asList(a,b,c);
		List<Comment> comments = commentRepository.findByArticleId(articleId);
		
		assertEquals(expected.toString(), comments.toString(), "4번 그르이 모든 댓글을 출력");
//		System.out.println("expected = " + expected);
//		System.out.println("comments = " + comments);
	}
	
//	@Test
//	void findByNickname() {
//		
//	}

}
