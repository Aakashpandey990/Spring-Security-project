package com.app.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
//@EnableMethodSecurity
public class AppSecurityConfig {
//	Authentication
//	@Bean
//	UserDetailsService detailsService(PasswordEncoder encoder) {
//
//		UserDetails admin = User.withUsername("adm1").password(encoder.encode("Pass1")).roles("ADMIN").build();
//
//		UserDetails user = User.withUsername("usr1").password(encoder.encode("Pass2")).roles("USER").build();
//
//		return new InMemoryUserDetailsManager(admin, user);
//	}

	@Bean
	PasswordEncoder encoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	SecurityFilterChain chain(HttpSecurity http) throws Exception {
//		return http.csrf().disable().authorizeHttpRequests().requestMatchers("/admin/**").authenticated().and()
//				.authorizeHttpRequests().requestMatchers("/public/**").permitAll().and().authorizeHttpRequests()
//				.requestMatchers("/user/**").authenticated().and().formLogin().and().build();

//		return http.csrf(csrf -> csrf.disable()) // Use lambda to disable CSRF
//				.authorizeHttpRequests(auth -> auth.anyRequest().authenticated() // Secured for
//				).httpBasic(Customizer.withDefaults())
//				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // Enable
//				.build();

		return http.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(
						auth -> auth.requestMatchers("/admin/**").hasAuthority("ADMIN").requestMatchers("/user/**")
								.hasAnyAuthority("USER", "ADMIN").requestMatchers("/public/**").permitAll())
				.httpBasic(Customizer.withDefaults()).build();

	}

	@Autowired
	private UserDetailsService userDetailsService;

	@Bean
	AuthenticationProvider authPro() {
		DaoAuthenticationProvider pro = new DaoAuthenticationProvider();
		pro.setPasswordEncoder(encoder());
		pro.setUserDetailsService(userDetailsService);
		return pro;
	}

	@Bean
	AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}

}
