package com.app.cm.services.impl;



import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.hibernate.validator.internal.util.logging.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.app.cm.entities.User;
import com.app.cm.helper.AppConstants;
import com.app.cm.helper.ResoureNotFoundException;
import com.app.cm.repositries.UserRepo;
import com.app.cm.services.UserServices;

@Service
public class UserServiceImpl implements UserServices {

	@Autowired
	private UserRepo userRepo;
	@Autowired
	private PasswordEncoder passwordEncoder;

	// private Logger logger = LoggerFactory.getL 
	
	@Override
	public User saveUser(User user) {

	// LONG STRING USERID GENERATION
	String userId = UUID.randomUUID().toString();
	user.setUserId(userId);
	// SAVING USER PASSWORD IN ENCODED FORMAT
	user.setPassword(passwordEncoder.encode((user.getPassword())));
	
	user.setRoleList(List.of(AppConstants.ROLE_USER));

	return	userRepo.save(user);		
	}

	@Override
	public Optional<User> getUserById(String id) {
		
		return userRepo.findById(id);
		
	}

	@Override
	public Optional<User> updateUser(User user) {
		
		User u = userRepo.findById(user.getUserId())
				.orElseThrow(
					()-> new ResoureNotFoundException()
				);
		
		u.setName(user.getName());
		u.setEmail(user.getEmail());
		u.setPassword(user.getPassword());
		u.setAbout(user.getAbout());
		u.setPhoneNum(user.getPhoneNum());
		u.setCountryCode(user.getCountryCode());
		u.setProfilePic(user.getProfilePic());

		u.setEnabled(user.isEnabled());
		u.setEmailVerified(user.isEmailVerified());
		u.setPhoneVerified(user.isPhoneVerified());
		u.setProvider(user.getProvider());
		u.setProviderUserId(user.getProviderUserId());

		User save = userRepo.save(u);
		return Optional.ofNullable(save);

	}

	@Override
	public void deleteUser(String id) {
		User u = userRepo.findById(id)
				.orElseThrow(
					()-> new ResoureNotFoundException()
				);
		
		userRepo.delete(u);
		
	}

	@Override
	public boolean isUserExist(String userId) {
		
		User u = userRepo.findById(userId)
				 .orElse(null);

		return ( u != null ? true : false );
	}

	@Override
	public User getByEmail(String email)
	{
		 User u =  userRepo.findByEmail(email);
		 return u;
	}


	
}
