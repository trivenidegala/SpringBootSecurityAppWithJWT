package com.vcube.sbsecapp02.controler;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserControler {
	@GetMapping("/public")
	String publiApi(){
		return "public api called";
	}
	
	@GetMapping("/user")
	String userApi() {
		return "user api called";
	}
	
	
	@GetMapping("/admin")
	String adminApi() {
		return "Admin Api called";
	}
	

}
