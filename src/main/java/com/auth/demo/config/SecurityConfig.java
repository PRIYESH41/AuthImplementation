package com.auth.demo.config;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	
	@Bean
	public PasswordEncoder getEncoder() {
		return new BCryptPasswordEncoder();
	}

	
	 @Bean
	 public UserDetailsService getUserDetailService() {
	  UserDetails adminUser = User.builder().username("admin").password(getEncoder().encode("admin")).roles("ADMIN").build();
	  UserDetails normalUser = User.builder().username("user").password(getEncoder().encode("password")).roles("USER").build();
	  
	  return new InMemoryUserDetailsManager(List.of(adminUser,normalUser));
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
