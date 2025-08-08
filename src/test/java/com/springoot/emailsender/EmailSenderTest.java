package com.springoot.emailsender;

import java.io.File;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.emailservice.app.service.EmailService;

@SpringBootApplication
public class EmailSenderTest 
{
	@Autowired
    private EmailService emailService;

    @Test
    void emailSenderTest() {
        System.out.println("Sending simple email...");
        emailService.sendEmail(
            "mdaquibahmed5@gmail.com", 
            "Email from Email_Project", 
            "This email is sent using Spring Boot while creating email service."
        );
    }

    @Test
    void sendHtmlInEmailTest() {
        String html = "<h1 style='color:red;border:1px solid red;'>Welcome to Learn Code With Durgesh</h1>";
        emailService.sendEmailWithHtml(
            "mdaquibahmed5@gmail.com",
            "HTML Email from Email_Project",
            html
        );
    }

    @Test
    void sendEmailWithFileTest() {
        File file = new File("C:\\Users\\YourUsername\\Documents\\sample.pdf"); // <-- UPDATE THIS PATH

        if (file.exists()) {
            emailService.sendEmailWithFile(
                "mdaquibahmed5@gmail.com",
                "Email with file attachment",
                "This email contains a file attachment.",
                file
            );
        } else {
            System.out.println("File not found: " + file.getAbsolutePath());
        }
    }
}

