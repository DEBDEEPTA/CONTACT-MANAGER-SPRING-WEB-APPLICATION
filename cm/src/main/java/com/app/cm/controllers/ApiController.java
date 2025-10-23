package com.app.cm.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.cm.entities.Contact;
import com.app.cm.services.ContactServices;

@RestController
@RequestMapping("/api")
public class ApiController {


@Autowired
private ContactServices contactServices;

@GetMapping("/contact/{contactId}")
public Contact getContactInfo(@PathVariable String contactId) {

    return contactServices.getContactById(contactId);
}


}
