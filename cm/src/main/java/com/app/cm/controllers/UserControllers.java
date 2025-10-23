package com.app.cm.controllers;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.app.cm.entities.Contact;
import com.app.cm.entities.User;
import com.app.cm.forms.ContactForm;
import com.app.cm.forms.ContactSearchForm;
import com.app.cm.helper.AlertMessage;
import com.app.cm.helper.MessageType;
import com.app.cm.services.ContactServices;
import com.app.cm.services.UserServices;
import com.app.cm.services.imageService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

@Controller
@RequestMapping("/user")
public class UserControllers {

    @Autowired
    private UserServices userServices;

    @Autowired
    private ContactServices contactServices;
    @Autowired
    private imageService imageService;

    

    @ModelAttribute // WILL BE EXECUTE FOR EACH CONTROLLLER(END POINTS)
    public void LogedInUserInfo(Model model, Principal principal) {
        System.out.println("Inside LogedInUserInfo Handaler");
        String email = principal.getName();

        System.out.println("User : ->" + email);
        User logedInUser = userServices.getByEmail(email);
        if (logedInUser == null) {
            model.addAttribute("logedInUser", null);
        } else {
            model.addAttribute("logedInUser", logedInUser);
        }

    }

    public String getLoggedInUserEmail(Principal principal) {
        return principal.getName();
    }

    @RequestMapping("/dashboard")
    public String dashboard() {
        System.out.println("dashboard Handaller called");
        return "user/dashboard";
    }

    @GetMapping("/profile")
    public String profile() {

        System.out.println("profile Handaller called");

        return "user/profile";
    }

    @GetMapping("/addcontact")
    public String addContact(Model model) { // SENDING BLANK CONTACTFORM TO THE FRONTEND FOR PLACEHOLDER
        ContactForm contactForm = new ContactForm();

        // // TESTING CHECKPOINT
        // contactForm.setName("MAHA DEV");
        // contactForm.setAddress("AGB LAYOUT");
        // contactForm.setEmail("maha@gmail.com");
        // contactForm.setPhoneNum("9876543210");
        // contactForm.setCountryCode("+1");

        // contactForm.setFavorite(false);

        // contactForm.setDescription("I am a software engineer");
        // contactForm.setInstaLink("https://www.instagram.com/maha");
        // contactForm.setLinkedinLink("https://www.linkedin.com/in/maha");
        // contactForm.setProfileImg(new MultipartFile("profile.jpg"));

        model.addAttribute("contactForm", contactForm);
        return "user/addcontact";
    }

    @GetMapping("/contacts")
    public String viewContacts(Model model,Principal principal) {
        String username = getLoggedInUserEmail(principal);
        User user = userServices.getByEmail(username);

        List<Contact> contacts = contactServices.getContactsByUser(user);
        model.addAttribute("UserContacts",contacts);
        model.addAttribute("contactSearchForm", new ContactSearchForm());
        return "user/contacts";
    }

    @PostMapping("/contacts")
    public String saveContact(@Valid @ModelAttribute ContactForm contactForm, BindingResult rBindingResult,
            HttpSession session, Principal principal) {
        // // TESTING CHECKPOINT
        // System.out.println("*************************************************");
        // System.out.println("Inside Save Contact Handaller");
        // System.out.println(contactForm.toString());
        // System.out.println("*************************************************");

        // CHECKPOINT
        System.out.println("Inside contacts (Post/Save) Handaller");
        // System.out.println(contactForm.toString());

        // SERVER SIDE VALIDATION
        if (rBindingResult.hasErrors()) {
            AlertMessage message = AlertMessage.builder()
            .content("Please Correct the following errors")
            .msgType(MessageType.red)
            .build();
            session.setAttribute("message", message);
            return "user/addcontact";
        }

        String username = getLoggedInUserEmail(principal);
        User user = userServices.getByEmail(username);

        // IMAGE PROCESSING
        // TEST CHECKPOINT
        // System.out.println("Image File : -->"+contactForm.getContactImg().getOriginalFilename());

        String imgUrl = imageService.uploadImg(contactForm.getContactImg());

        // CONVERTING CONTACTROM TO -> CONTACT ENTITY
        Contact contact = new Contact();

        contact.setUser(user);

        contact.setName(contactForm.getName());
        contact.setAddress(contactForm.getAddress());
        contact.setEmail(contactForm.getEmail());
        contact.setPhoneNum(contactForm.getPhoneNum());
        contact.setCountryCode(contactForm.getCountryCode());
        contact.setFavorite(contactForm.isFavorite());
        contact.setDescription(contactForm.getDescription());
        contact.setInstaLink(contactForm.getInstaLink());
        contact.setLinkedinLink(contactForm.getLinkedinLink());
        contact.setPicture(imgUrl);

        // USING BUILDER DESING PATTERN
        // DECLARING VALUE FOR THE FIELDS(content & msgType) OF THE AlertMessage CLASS

        AlertMessage message = AlertMessage.builder()
                .content("Contact Saved Sucessfully!")
                .msgType(MessageType.green)
                .build();

        session.setAttribute("message", message);

        contactServices.saveContact(contact);

        return "redirect:/user/addcontact";
    }


    @GetMapping("/customSearchContacts")
    public String customSearchContacts(@ModelAttribute ContactSearchForm contactSearchForm ,@RequestParam("keyword") String keyword,
       @RequestParam("field") String field,Model model, Principal principal)
    {
       //TESTING CHECKPOINT
        System.out.println("Inside customSearchContacts Handaller");
        System.out.println("Keyword : -->"+contactSearchForm.getKeyword());
        System.out.println("Field : -->"+contactSearchForm.getField());


        User currentUser = userServices.getByEmail(getLoggedInUserEmail(principal));
        List<Contact> searchedContacts = new ArrayList<>();

        if(contactSearchForm.getField().equalsIgnoreCase("name"))
        {
            searchedContacts = contactServices.searchByName(currentUser, contactSearchForm.getKeyword());
        }
        else if(contactSearchForm.getField().equalsIgnoreCase("email"))
        {
            searchedContacts = contactServices.searchByEmail(currentUser,contactSearchForm.getKeyword());
        }
        else if(contactSearchForm.getField().equalsIgnoreCase("phone"))
        {
            searchedContacts = contactServices.searchByPhoneNum(currentUser, contactSearchForm.getKeyword());
        }

        model.addAttribute("contactSearchForm", contactSearchForm);
        model.addAttribute("UserContacts", searchedContacts);

       
        return "user/searchedcaontacts";
    }

}
