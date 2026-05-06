package com.example.firstproject.entity;


import com.example.firstproject.dto.CommentForm;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Comment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name="article_id")
	private Article article;
	
	@Column
	private String nickname;
	
	@Column
	private String body;

	public static Comment createComment(CommentForm dto, Article article2) {
		// TODO Auto-generated method stub
		if (dto.getId() != null) 
			throw new IllegalArgumentException("댓글 생성 실패 댓글의 id가 없어야 합니다.");
		if (dto.getArticleId() != article2.getId()) 
			throw new IllegalArgumentException("댓글 생성 실패 게시글의 id가 잘못됐습니다.");
		return new Comment(
				dto.getId(),
				article2,
				dto.getNickname(),
				dto.getBody()
				);
	}

	public void patch(CommentForm dto) {
		// TODO Auto-generated method stub
		if (this.id != dto.getId())
			throw new IllegalArgumentException("댓글 수정 실패 잘못된 id가 입력됐습니다.");
		if(dto.getNickname() != null)
			this.nickname = dto.getNickname();
		if (dto.getBody() != null)
			this.body = dto.getBody();
	}
}
