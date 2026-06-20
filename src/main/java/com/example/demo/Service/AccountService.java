package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Users;
import com.example.demo.Repository.UsersRepository;

@Service
public class AccountService {
	@Autowired
	UsersRepository userrec;
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
	public void saveUser(Users user) {
		String hashedPassword = encoder.encode(user.getPassword());
		user.setPassword(hashedPassword);
		userrec.save(user);
	}
	public boolean doesExist(String username) {
		Users temp =userrec.findByUsername(username);
		if(temp!=null)return true;
		else return false;
	}
	public Users login(Users user) {
		Users current = userrec.findByUsername(user.getUsername());
		if(current==null) return null;
		if(encoder.matches(user.getPassword(),current.getPassword())) {
				return current;
		}
		return null;
	}
}
