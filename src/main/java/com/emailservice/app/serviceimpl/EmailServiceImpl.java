package com.emailservice.app.serviceimpl;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//import org.apache.logging.log4j.Logger;
import org.eclipse.angus.mail.handlers.multipart_mixed;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
//import com.springboot.emailproject.EmailService;
//import com.springboot.emailproject.InputStream;

import com.emailservice.app.service.EmailService;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailServiceImpl implements EmailService
{ 
	private Logger logger = (Logger) LoggerFactory.getLogger(EmailServiceImpl.class); 

	@Autowired
	private JavaMailSender mailSender;
	

	public EmailServiceImpl(JavaMailSender mailSender) {
		super();
		this.mailSender = mailSender;
	}

	@Override
	public void sendEmail(String to, String subject, String message) 
	{
		SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
		simpleMailMessage.setTo(to);
		simpleMailMessage.setSubject(subject);
		simpleMailMessage.setText(message);
		simpleMailMessage.setFrom("mdaquibahmed5gmail.com");
		mailSender.send(simpleMailMessage);
		logger.info("Email has been sent..");
	}

	@Override
	public void sendEmail(String[] to, String subject, String message) 
	{
		SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
		simpleMailMessage.setTo(to);
		simpleMailMessage.setSubject(subject);
		simpleMailMessage.setText(message);
		simpleMailMessage.setFrom("mdaquibahmed5@gmail.com");
		mailSender.send(simpleMailMessage);
		
	}

	@Override
	public void sendEmailWithHtml(String to, String subject, String htmlContent) 
	{
		MimeMessage simpleMailMessage = mailSender.createMimeMessage();
		try {
			MimeMessageHelper helper = new MimeMessageHelper(simpleMailMessage,true, "UTF-8");
			helper.setTo(to);
			helper.setSubject(subject);
			helper.setFrom("mdaquibahmed@gmail.com");
			helper.setText(htmlContent,true);
			mailSender.send(simpleMailMessage);
		} 
		catch (MessagingException e) 
		{
			throw new RuntimeException(e);
		}
		
	}


	@Override
	public void sendEmailWithFile(String to, String subject, String message, File file) 
	{
		MimeMessage mimeMessage = mailSender.createMimeMessage();
		
		try 
		{
			MimeMessageHelper helper = new MimeMessageHelper(mimeMessage,true);
			helper.setFrom("mdaquibahmed@gmail.com");
			helper.setTo(to);
			helper.setText(message);
			helper.setSubject(subject);
			FileSystemResource fileSystemResource = new FileSystemResource(file);
			helper.addAttachment(fileSystemResource.getFilename(), file);
			mailSender.send(mimeMessage);
			logger.info("Email send success");
		} 
		catch (MessagingException e) 
		{
			throw new RuntimeException(e);
		}		
	}
	
	

	@Override
	public void sendEmailWithFile(String to, String subject, String message, InputStream is)
	{
		MimeMessage mimeMessage = mailSender.createMimeMessage();
		
		try 
		{
			MimeMessageHelper helper = new MimeMessageHelper(mimeMessage,true);
			helper.setFrom("mdaquibahmed@gmail.com");
			helper.setTo(to);
			helper.setText(message);
			helper.setSubject(subject);
			File file = new File("src/main/resources/email/test.png");
			Files.copy(is,file.toPath(),StandardCopyOption.REPLACE_EXISTING);
			FileSystemResource fileSystemResource = new FileSystemResource(file);
			helper.addAttachment(fileSystemResource.getFilename(), file);
			
			
			mailSender.send(mimeMessage);
			logger.info("Email send success");
		} 
		catch (MessagingException e) 
		{
			throw new RuntimeException(e);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
