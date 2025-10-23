package com.app.cm;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.app.cm.services.EmailService;

@SpringBootTest
class CmApplicationTests {

	@Test
	void contextLoads() {
	}

	@Autowired
	private EmailService emailService;

	@Test
	void sendEmailTest() {
		emailService.sendEmail(
			"deep.g.o8.2oo3@gmail.com", 
			"mail test", 
			"mail test body");
	}


}
