package com.example.firstproject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.firstproject.dto.PredictRequest;
import com.example.firstproject.dto.PredictResponse;
import com.example.firstproject.service.AiService;

@RestController
@RequestMapping("/api/ai")
public class AiController {
	@Autowired
    private AiService aiService;


    @PostMapping("/predict")
    public PredictResponse predict(@RequestBody PredictRequest request) {
        return aiService.predict(request);
    }
//
//    @PostMapping("/predict")
//    public String predict(PredictRequest request, Model model) {
//        PredictResponse response = aiService.predict(request);
//        model.addAttribute("mpg", response.mpg());
//        return "articles/predict";
//    }
}