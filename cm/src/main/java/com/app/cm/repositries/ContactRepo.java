package com.app.cm.repositries;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.app.cm.entities.Contact;
import com.app.cm.entities.User;
@Repository
public interface ContactRepo extends JpaRepository<Contact, String> {

   // CUSTOM HQL QUERY
    @Query("SELECT c FROM Contact c WHERE c.user.userId = :userId")
    List<Contact> getAllContactsByUserId(String userId);

    // CUSTOM FINDER METHOD
    List<Contact> findByUser(User user);

    Optional<Contact> findById(String contactId);


   
    // HQL SEARCH METHODS
    @Query("FROM Contact c WHERE c.user = :user AND (c.name LIKE :searchPatternUpper OR c.name LIKE :searchPatternLower)")
    List<Contact> GetByNameContaining(@Param("user") User user, @Param("searchPatternUpper") String searchPatternUpper, @Param("searchPatternLower") String searchPatternLower);
    
    @Query("FROM Contact c WHERE c.user = :user AND (c.email LIKE :searchPatternUpper OR c.email LIKE :searchPatternLower)")
     List<Contact> getByEmailContaining(@Param("user") User user, @Param("searchPatternUpper") String searchPatternUpper, @Param("searchPatternLower") String searchPatternLower);

    
    @Query("FROM Contact c WHERE c.user = :user AND (c.phoneNum LIKE :searchPatternUpper OR c.phoneNum LIKE :searchPatternLower)")
    List<Contact> getByPhoneNumContaining(@Param("user") User user, @Param("searchPatternUpper") String searchPatternUpper, @Param("searchPatternLower") String searchPatternLower);
    
}
