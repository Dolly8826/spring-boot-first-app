package com.example.spring_boot_first_app.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AppController{
	@GetMapping("/")
	public String showHomePage() {
		return "home";// This will map to /templates/home.html
	}
	@GetMapping("/test")
		public String testPage() {
			return "test";// This will map to /templates/test.html
		}
	@PostMapping("/login")
	public String loginValidate(@RequestParam String uname , @RequestParam String psw) {
		System.out.println("inside login validate");
		if(uname.equalsIgnoreCase("admin") && psw.equalsIgnoreCase("123")) {
			System.out.println("user credentails is correct ");
			return "Dashboard";
		}
		else {
			System.out.println("user credentails is not correct");
		}
		
	}
	}
