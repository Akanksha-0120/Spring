package com.jsp.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.jsp.Model.User;

@Controller
public class DemoController {

	//to return only view
	
	@RequestMapping("/hi")
	public String get() {
		return "index";
	}
	
	//to return only view(but implicitly transfer data from controller to view)
	
	@RequestMapping("/hello")
	public String sayHello(Model model) {
		model.addAttribute("myname","Akanksha");
		return "welcome";
	}
	
	@RequestMapping("/display")
	public ModelAndView display() {
		 ModelAndView mv=new ModelAndView();
		 mv.addObject("username", "Rahul");
		 mv.setViewName("show");
		 return mv;
	}
	
	@RequestMapping("/info")
	@ResponseBody
	public String info() {
		return "Hii I am Akku";
	}
	
	
	//to get user form
	@GetMapping("/get")
	public String userform() {
		return "user";
	}
	
	
	//to handle form submission by accepting input values individually as parameters
	@PostMapping("/save")
	public String saveUserInfo(@RequestParam("myname") String name, @RequestParam ("myage") String age,Model model) {
		
		model.addAttribute("name", name);
		model.addAttribute("age", age);
		
		return "saveUser";
	}
	
	
	//to get form
	@GetMapping("/form")
	public String showForm(){
		return "form";
	}
	
	
	//to handle form submission by accepting user input directly into java project
	@PostMapping("/submitForm")
	public String submit(@ModelAttribute User user,Model model) {
		model.addAttribute("user",user);
		return "details";
	}
	
}
