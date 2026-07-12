package com.example.demo.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
@Service
public class UserServiceImpl implements UserService {
 @Autowired
	UserRepository repo;
	@Override
	public User register(User user) {
		
		return  repo.save(user);
	}
	@Override
	public User login(String email, String password) {
		User user=repo.findByEmail(email);
		if(user!=null && user.getPassword().equalsIgnoreCase(password)) {
			return user;
		}
		return null;
	}

}