package com.example.firstproject.dto;

import com.example.firstproject.entity.Comment;
import com.example.firstproject.repository.ArticleRepository;
import com.example.firstproject.entity.Article;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class CommentForm {
	private Long id;
	private Long articleId;
	private String nickname;
	private String body;
	
	

	public static CommentForm createCommentForm(Comment c) {
		// TODO Auto-generated method stub

		return new CommentForm(
				c.getId(),
				c.getArticle().getId(),
				c.getNickname(),
				c.getBody()
				);
	}

	
}
