package com.auth.demo.config;

import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public PasswordEncoder getEncoder() {
		return new BCryptPasswordEncoder();
	}

	//Default table use for for authentication is users and authorities
	
	@Bean
	public UserDetailsService userDetailsService(@Autowired DataSource dataSource) {
		JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);
		// Create users and roles if they don't exist
		if (!jdbcUserDetailsManager.userExists("admin")) {
			UserDetails user = User.builder().username("admin").password(getEncoder().encode("admin")).roles("ADMIN")
					.build();
			jdbcUserDetailsManager.createUser(user);
		}
		if (!jdbcUserDetailsManager.userExists("user")) {
			UserDetails user = User.builder().username("user").password(getEncoder().encode("password")).roles("USER")
					.build();
			jdbcUserDetailsManager.createUser(user);
		}

		return jdbcUserDetailsManager;
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		return http.csrf().disable()
				.authorizeHttpRequests(a -> a.requestMatchers("/protect/admin/**").hasRole("ADMIN")
						.requestMatchers("/protect/user/**").hasRole("USER").requestMatchers("/protect/**")
						.authenticated().anyRequest().permitAll())
				.formLogin(Customizer.withDefaults()).build();
	}

}
