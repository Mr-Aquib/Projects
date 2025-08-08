package com.emailservice.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.emailservice.app.service.EmailService;

@RestController
@RequestMapping("api/v1")
public class EmailController 
{
	@Autowired
	private EmailService emailService;
	
	@PostMapping("/sendemail")
	public ResponseEntity<String> sendEmailToSinglePerson(@RequestBody EmailRequestDto emailRequestDto)
	{
		emailService.sendEmail(emailRequestDto.getTo(), emailRequestDto.getSubject(), emailRequestDto.getMessage());
		return null;
		
	}
}
