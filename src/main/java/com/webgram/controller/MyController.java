package com.webgram.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.webgram.DTO.request.RequestDto;

@Controller
public class MyController {

	@GetMapping("/login")
	public String sayHello() {
		
		return "login";
	}
	
	@PostMapping("/loginProcess")
	public String satrtLogin(@RequestBody RequestDto dto) {
		
		System.out.println(dto.getEmail());
		System.out.println(dto.getPassword());
		
		return "loginProcess";
	}
	
	@GetMapping("/welcome")
	public String sayWelcome() {
		
		return "welcome";
	}
	@GetMapping("/logout")
	public String doLogOut() {
		
		return "login";
	}
}
