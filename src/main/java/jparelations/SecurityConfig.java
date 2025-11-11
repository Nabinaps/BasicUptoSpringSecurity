package jparelations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Component;
@Configuration
public class SecurityConfig {
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	    http
	        .csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**", "/employees/**")) // allow POST/PUT/DELETE for /users
	        .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
	        .authorizeHttpRequests(auth -> auth
	            .requestMatchers("/h2-console/**").permitAll()
	            .requestMatchers("/employees/**").permitAll() // allow all user APIs
	            .anyRequest().permitAll() // everything else also public
	        );
	    return http.build();
	}

}
