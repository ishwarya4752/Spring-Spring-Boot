package com.example.demo2.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
	@RequestMapping("/add")
	public int addition() {
		int a=20;
		int b=40;
		return a+b;
		
	}
	

}
