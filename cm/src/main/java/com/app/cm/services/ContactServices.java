package com.app.cm.services;

import java.util.List;

import com.app.cm.entities.Contact;
import com.app.cm.entities.User;

public interface ContactServices {

    Contact saveContact(Contact contact);

    List<Contact> getContactsByUserId(String userId);

    List<Contact> getContactsByUser(User user);

    Contact getContactById(String contactId);

    //SEARCH CONTACTS

    List<Contact> searchByName(User user, String name);
    List<Contact> searchByEmail(User user, String email);
    List<Contact> searchByPhoneNum(User user, String phoneNum);

    //FAVORITE CONTACTS
    // List<Contact> searchByFavorite(Boolean favorite);


}
