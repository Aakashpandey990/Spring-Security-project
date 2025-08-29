package com.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.app.entity.User;
import com.app.repo.UserRepo;

@SpringBootApplication
public class SpringSecurityApplication implements ApplicationRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityApplication.class, args);
	}

	@Autowired
	private UserRepo repo;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public void run(ApplicationArguments args) throws Exception {
		repo.save(new User(1, "admin", passwordEncoder.encode("123456"), "ADMIN"));
		repo.save(new User(2, "user", passwordEncoder.encode("123"), "USER"));

//		User byUsername = repo.findByUsername("admin");
//		System.out.println(byUsername);

	}

}
