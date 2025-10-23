package com.app.cm.repositries;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.cm.entities.User;

@Repository
public interface UserRepo extends JpaRepository<User, String> {

    User findByEmail(String email);

}
