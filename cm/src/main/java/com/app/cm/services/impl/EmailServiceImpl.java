package com.app.cm.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.app.cm.services.EmailService;



@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender eMailSender;

    @Value("${spring.mail.properties.mail.smtp.from}")
    private String sender;

    @Override
    public void sendEmail(String to, String subject, String body) 
    {
        try
        {
            SimpleMailMessage mailMessage = new SimpleMailMessage(); 
            mailMessage.setTo(to);
            mailMessage.setSubject(subject);
            mailMessage.setText(body);
            mailMessage.setFrom(sender);

            
            eMailSender.send(mailMessage);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

}
