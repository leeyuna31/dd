package com.example.firstproject.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class SecondController {
	@GetMapping("/random-quote")
	public String quote(Model model) {
		String quotes[] = {
				"행복은 습관이다." + "-하버드-",
				"고개 숙이지 마십시오. 세상을 똑바로 정면으로" + "헬렌 켈러"
		};
		int randInt = (int) (Math.random()*quotes.length);
		model.addAttribute("randomQuote", quotes[randInt]);
		return "quote";
	}
}
