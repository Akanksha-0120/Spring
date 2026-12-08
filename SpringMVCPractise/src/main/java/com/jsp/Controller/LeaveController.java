package com.jsp.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.jsp.Model.Employee;

@Controller
public class LeaveController {

	@RequestMapping("/home")
	public String home() {
		return "home";
	}
	
	@RequestMapping("/leaveForm")
	public String showLeaveForm() {
		return "leaveForm";
	}
	
	@PostMapping("/submitForm")
	public String submitLeave(@ModelAttribute Employee emp,Model mod ) {
		mod.addAttribute("employee", emp);
		
		return "success";
	}
}
