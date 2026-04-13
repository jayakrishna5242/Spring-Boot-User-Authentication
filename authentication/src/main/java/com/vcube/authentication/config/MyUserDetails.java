package com.vcube.authentication.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.vcube.authentication.model.Rider;
import com.vcube.authentication.repository.RiderRepo;

public class MyUserDetails implements UserDetailsService {

	@Autowired
	PasswordEncoder encoder;
	
	@Autowired
	RiderRepo repo;
	
	private User user;
	

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
		Rider r=repo.findByEmail(email);
		
		if(r==null) throw new UsernameNotFoundException("Not Found USer with email"+email);
		
		UserDetails user = User
				.withUsername(r.getEmail())
				.password(encoder.encode(r.getPassword()))
			    .roles("ADMIN")
			    .build();
		return user;
		
	}

}
