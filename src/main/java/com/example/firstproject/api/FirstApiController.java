package com.example.firstproject.api;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.beans.factory.annotation.Autowired;


@RestController
public class FirstApiController {
	@GetMapping("/api/hello")
	public String hello() {
		return "hello world";
	}
}
