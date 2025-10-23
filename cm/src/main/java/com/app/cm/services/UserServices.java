package com.app.cm.services;

import java.util.Optional;

import com.app.cm.entities.User;

public interface UserServices {
	
	User saveUser(User user);
	Optional<User> getUserById(String id);
	Optional<User> updateUser(User user);
	
	void deleteUser(String id);
	
	boolean  isUserExist(String userId);

	User getByEmail(String email);

}
