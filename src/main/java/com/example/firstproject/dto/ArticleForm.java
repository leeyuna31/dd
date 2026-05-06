package com.example.firstproject.dto;

import com.example.firstproject.entity.Article;
import lombok.AllArgsConstructor;
import lombok.ToString;
import lombok.Setter;
import lombok.Getter;

@AllArgsConstructor
@ToString
@Setter
@Getter
public class ArticleForm {
	private Long id;
	private String title;
	private String content;
	public ArticleForm() {
		
	}



	public Article toEntity() {
		// TODO Auto-generated method stub
		return new Article(id, title, content);
	}

}
