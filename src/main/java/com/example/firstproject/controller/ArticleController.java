package com.example.firstproject.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.ui.Model;
import com.example.firstproject.dto.ArticleForm;
import com.example.firstproject.dto.CommentForm;
import com.example.firstproject.dto.PredictRequest;
import com.example.firstproject.dto.PredictResponse;
import com.example.firstproject.entity.Article;
import com.example.firstproject.repository.ArticleRepository;
import com.example.firstproject.service.AiService;
import com.example.firstproject.service.ArticleService;
import com.example.firstproject.service.CommentService;

import lombok.extern.slf4j.Slf4j;


@Slf4j
@Controller
public class ArticleController {
	@Autowired
	private ArticleRepository articleRepository;
	@Autowired
	private CommentService commentService;
	@Autowired
	private ArticleService articleService;
	@Autowired
	private AiService aiService;
	
    @GetMapping("/predict")
    public String predictPage() {
        return "articles/predict";
    }

//    @PostMapping("/predict")
//    public String predict(
//            PredictRequest request,
//            Model model
//    ) {
//        PredictResponse response = aiService.predict(request);
//        model.addAttribute("mpg", response.mpg());
//        return "articles/predict";
//    }
	
	@GetMapping("/articles/new")
	public String newArticleForm() {
		return "redirect:articles/new";
	}
	
	@PostMapping("/articles/create")
	public String createArticle(ArticleForm form) {
		log.info(form.toString()); /*로그 나타낼 수 있는거 */
//		System.out.println(form.toString());
		Article article = form.toEntity();
		log.info(article.toString());
//		System.out.println(article.toString());
		Article saved = articleRepository.save(article);
		log.info(saved.toString());
//		System.out.println(saved.toString());
		return "redirect:/articles/" + saved.getId();

	}
	
	@GetMapping("/articles/{id}")
	public String show(@PathVariable("id") Long id, Model model) {
		Article articleEntitiy = articleRepository.findById(id).orElse(null);
		List<CommentForm> commentDtos = commentService.comments(id);
		model.addAttribute("article", articleEntitiy);
		model.addAttribute("commentDtos",commentDtos);
		log.info("id:"+id);
		log.info(articleEntitiy.toString());
		return "articles/show";
	}
	
	@GetMapping("/articles")
	public String index(Model model) {
		ArrayList<Article> articleEntityList = articleRepository.findAll();
		model.addAttribute("articleList", articleEntityList);
		return "articles/index";
	}
	
	@GetMapping("/articles/{id}/edit")
	public String edit(@PathVariable("id") Long id, Model model) {
		Article articleEntity = articleRepository.findById(id).orElse(null);
		model.addAttribute("article", articleEntity);
		return "articles/edit";
	}	
	
	@PostMapping("/articles/update")
	public String update(ArticleForm articleForm) {
		Article articleEntity = articleForm.toEntity();
		Article target = articleRepository.findById(articleEntity.getId()).orElse(null);
		if (target != null) articleRepository.save(articleEntity);
		return "redirect:/articles/" + articleEntity.getId();
	}
	
	@GetMapping("/articles/{id}/delete")
	public String delete(@PathVariable("id") Long id, RedirectAttributes rttr) {
		Article target = articleRepository.findById(id).orElse(null);
		if (target != null) {
			articleRepository.delete(target);
			rttr.addFlashAttribute("msg", "삭제되었습니다!");
		}
		return "redirect:/articles";
	}
	
}
