package com.example.SampleDbConAWS.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SampleDbConAWS.model.UserDb;
import com.example.SampleDbConAWS.repository.UserDbRepository;

@RestController
@RequestMapping("/api/users") // Base URL for all endpoints in this controller
public class UserController {

	@Autowired
	public UserDbRepository userDbRepository;

	@PostMapping
	public UserDb addUser(@RequestBody UserDb userDb)
	{
		return userDbRepository.save(userDb);
	}

	@GetMapping
	public List<UserDb> getAllUsers()
	{
		return userDbRepository.findAll();
	}


}
