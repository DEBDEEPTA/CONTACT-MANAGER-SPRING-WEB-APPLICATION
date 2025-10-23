package com.app.cm.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


import com.app.cm.entities.User;
import com.app.cm.forms.UserForm;
import com.app.cm.helper.AlertMessage;
import com.app.cm.helper.MessageType;
import com.app.cm.services.UserServices;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;



@Controller
public class PageControllers {

	@Autowired
	private UserServices userServices;
	

	@GetMapping("/")
	public String index()
	{
		return"home";
	}



	@GetMapping("/home")
	public String home()
	{	//BREAKPOINT
		System.out.println("Inside Home Handaller");
		
		return "home";
	}
	
	@GetMapping("/about")
	public String about()
	{	//BREAKPOINT
		System.out.println("Inside about Handaller");
		
		return "about";
	}
	
	@GetMapping("/services")
	public String services()
	{	//BREAKPOINT
		System.out.println("Inside services Handaller");
		
		return "services";
	}
	
	@GetMapping("/contact")
	public String contact()
	{	//BREAKPOINT
		System.out.println("Inside contact Handaller");
		
		return "contact";
	}
	
	@GetMapping("/signup")
	public String signup(Model model)
	{	//BREAKPOINT
		System.out.println("Inside signup Handaller");
		
		UserForm userForm = new UserForm();
		// userForm.setName("Dev");
		model.addAttribute("userForm", userForm);		
		return "signup";
	}
	
	@GetMapping("/login")
	public String loginGet()
	{	//BREAKPOINT
		System.out.println("Inside loginGet Handaller");
		
		return "login";
	}

	@PostMapping("/login")
	public String loginPost()
	{	//BREAKPOINT
		System.out.println("Inside loginPost Handaller");
		
		return "login";
	}
	
	
	
	// PROCESSING SIGNUP REGISTER
	
	@PostMapping("/do-signup")
	public String processSignup( @Valid @ModelAttribute UserForm userForm, BindingResult rBindingResult, HttpSession session)
	{
		// BREAKPOINT
		System.out.println("Inside do-signup Handaller");
		System.out.println(userForm);

		// SERVER SIDE VALIDATION
		if(rBindingResult.hasErrors()){
			return "signup";
		}


		// // CONVERTING FROM USERFROM TYPE OBJ. TO -> USER TYPE OBJ.
		// User u = User.builder()
		// .name(userForm.getName())
		// .email(userForm.getEmail())
		// .about(userForm.getAbout())
		// .countryCode(userForm.getCountryCode())
		// .password(userForm.getPassword())
		// .phoneNum(userForm.getPhoneNum())
		// .build();

		// ALTERNAT APPROACH INSTED OF BUILDER

		User user = new User();
		user.setName(userForm.getName());
		user.setEmail(userForm.getEmail());
		user.setAbout(userForm.getAbout());
		user.setCountryCode(userForm.getCountryCode());
		user.setPassword(userForm.getPassword());
		user.setPhoneNum(userForm.getPhoneNum());
		user.setProfilePic("./resources/static/media/defaultProfile.png");

		// USING BUILDER DESING PATTERN
		// DECLARING VALUE FOR THE FIELDS(content & msgType) OF THE AlertMessage CLASS 

		AlertMessage message = AlertMessage.builder()
					.content("Registraion Sucessful!")
					.msgType(MessageType.green)
					.build();


		session.setAttribute("message",message);
		
		userServices.saveUser(user);

		return "redirect:/signup";
	}

	// @GetMapping("/logout")
	// public String logout()
	// {	
	// 	System.out.println("Inside logout Handaller");
	// 	return"login";
	// }
	
}
