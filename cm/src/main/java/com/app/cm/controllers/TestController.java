package com.app.cm.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class TestController {

	
	@GetMapping("/health")
	@ResponseBody
	public String Health()
	{	//BREAKPOINT
		System.out.println("Inside Health Handaller");
		return "Project is Live";
	}
	
}
