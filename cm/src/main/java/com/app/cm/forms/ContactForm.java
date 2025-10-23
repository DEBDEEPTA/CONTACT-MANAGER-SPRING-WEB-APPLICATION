package com.app.cm.forms;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ContactForm {

    @NotBlank(message = "Name is required")
	@Size(min=3, message = "Min 3 Characters is required")
    private String name;

    @NotBlank(message = "Phone Number is required")
	@Size(min=10,max=10, message = "Invalid Phone Number")
    private String phoneNum;


    private String countryCode;

    @Email(message = "Invalid Email Address")
    @NotBlank(message = "Email is required")
    private String email;
    
    private String address;
    private String description; // about
    private boolean favorite;

    private String instaLink;
	private String linkedinLink;


    private MultipartFile contactImg;

}
