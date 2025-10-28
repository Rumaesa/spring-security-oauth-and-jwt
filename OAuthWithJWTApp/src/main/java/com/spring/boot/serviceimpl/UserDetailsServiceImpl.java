package com.spring.boot.serviceimpl;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.spring.boot.entity.Employee;
import com.spring.boot.repository.UserRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

	 private final UserRepository userRepository;

	    public UserDetailsServiceImpl(UserRepository userRepository) {
	        this.userRepository = userRepository;
	    }
	    
	    @Autowired
	    private PasswordEncoder passwordEncoder;

	    String encodedPassword = passwordEncoder.encode("password");
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Employee employee = userRepository.findByUsername(username)
	                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

		return new User(
                employee.getUsername(),
                employee.getPassword(), // already hashed
                Collections.singletonList(new SimpleGrantedAuthority(employee.getRole()))
        );
	}

}
