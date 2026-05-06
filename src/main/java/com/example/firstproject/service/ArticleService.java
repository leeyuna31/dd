package com.example.firstproject.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.firstproject.dto.ArticleForm;
import com.example.firstproject.dto.PredictRequest;
import com.example.firstproject.dto.PredictResponse;
import com.example.firstproject.entity.Article;
import com.example.firstproject.repository.ArticleRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ArticleService {
	@Autowired
	private ArticleRepository articleRepository;
	
	@Autowired
	private AiService aiService;

	public List<Article> index() {
		// TODO Auto-generated method stub
		return articleRepository.findAll();
	}

    public void predictExample() {

        PredictRequest request = new PredictRequest(
                4,
                120,
                95,
                2500,
                15,
                80,
                1,
                0,
                0
        );

        PredictResponse result = aiService.predict(request);

        System.out.println(result.mpg());
    }
    
	public Article show(Long id) {
		// TODO Auto-generated method stub
		return articleRepository.findById(id).orElse(null);
	}


	public Article create(ArticleForm dto) {
		// TODO Auto-generated method stub
		Article article = dto.toEntity();
		if (article.getId() != null) return null;
		return articleRepository.save(article);
	}

	public Article update(Long id, ArticleForm dto) {
		// TODO Auto-generated method stub
		Article article = dto.toEntity();
		log.info("id:{}, article:{}", id, article.toString());
		Article target = articleRepository.findById(id).orElse(null);
		if (target == null || id != dto.getId()) {
			log.info("잘못된 요청 id:{}, article:{}", id, article.toString());
			return null;
		}
		target.patch(article);
		Article updated = articleRepository.save(target);
		return updated;
		
	}

	public Article delete(Long id) {
		// TODO Auto-generated method stub
		Article article = articleRepository.findById(id).orElse(null);
		if (article == null) {
			return null;
		}
		articleRepository.delete(article);
		return article;
	}

	@Transactional
	public List<Article> createArticles(List<ArticleForm> dtos) {
		// TODO Auto-generated method stub
		List<Article> articleList = dtos.stream()
				.map(dto->dto.toEntity())
				.collect(Collectors.toList());
		
		articleList.stream()
		.forEach(article->articleRepository.save(article));
		
		articleRepository.findById(-1L)
		.orElseThrow(()->new IllegalArgumentException("결제 실패!"));
		
		return articleList;
	}

	public PredictResponse predict(PredictRequest request) {
		// TODO Auto-generated method stub
        PredictResponse result =
                aiService.predict(request);

        return result;
	}
	
	
	
	
}
