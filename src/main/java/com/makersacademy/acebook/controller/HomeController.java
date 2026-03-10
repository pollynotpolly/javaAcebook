package com.makersacademy.acebook.controller;

import com.makersacademy.acebook.model.Post;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class HomeController {
	@RequestMapping(value = "/")
	public RedirectView index() {
		return new RedirectView("/home");
	}

	@GetMapping("/home")
	public ModelAndView homeView(){
		ModelAndView modelAndView = new ModelAndView("home");

		return modelAndView;
	}
}


