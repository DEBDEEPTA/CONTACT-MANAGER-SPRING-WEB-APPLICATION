package com.app.cm.services.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.cm.entities.Contact;
import com.app.cm.entities.User;
import com.app.cm.repositries.ContactRepo;
import com.app.cm.repositries.UserRepo;
import com.app.cm.services.ContactServices;

@Service
public class ContactServiceImpl implements ContactServices {

    @Autowired
    private ContactRepo contactRepo;
    @Autowired
    private UserRepo userRepo;


    @Override
    public Contact saveContact(Contact contact) {
        try{
            String contactId = UUID.randomUUID().toString();
            contact.setContactId(contactId);
            Contact savedContact = contactRepo.save(contact);
            return savedContact;
        }catch(Exception e)
        {
            throw new RuntimeException("Failed to save contact ->", e);
        }                 
    }

    @Override
    public List<Contact> getContactsByUserId(String userId) {
        
        try{
            return contactRepo.getAllContactsByUserId(userId);
        }catch(Exception e)
        {
            throw new RuntimeException("Failed to get contacts by user id -> "+e);
        }
        
    }

    @Override
    public List<Contact> getContactsByUser(User user) {
       return contactRepo.findByUser(user);
    }


    //SEARCH METHODS

    @Override
    public List<Contact> searchByName( User user, String name) {
        return contactRepo.GetByNameContaining(user, "%"+name.toUpperCase()+"%", "%"+name.toLowerCase()+"%");
    }

    @Override
    public List<Contact> searchByEmail(User user, String email) {
        return contactRepo.getByEmailContaining(user, "%"+email.toUpperCase()+"%", "%"+email.toLowerCase()+"%");
    }

    @Override
    public List<Contact> searchByPhoneNum(User user, String phoneNum) {
        return contactRepo.getByPhoneNumContaining(user, "%"+phoneNum.toUpperCase()+"%", "%"+phoneNum.toLowerCase()+"%");
    }


    @Override
    public Contact getContactById(String contactId) {
        return contactRepo.findById(contactId).orElse(null);
    }
    
}
