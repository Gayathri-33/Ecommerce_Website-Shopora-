package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;

public class HomeController {
	@GetMapping("/home")
	public String homepage(){
		return "home";
	}
	
//	public String home(HttpSession session,Model model) {
//		User user =session.getAttribute("user");
//		if(user==null) {
//			return "redirect:/login";
//		}
//		model.addAttribute(user)
//	}
}
