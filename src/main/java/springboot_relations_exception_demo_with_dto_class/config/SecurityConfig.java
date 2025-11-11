package springboot_relations_exception_demo_with_dto_class.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	    http
	        .csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**", "/users/**")) // allow POST/PUT/DELETE for /users
	        .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
	        .authorizeHttpRequests(auth -> auth
	            .requestMatchers("/h2-console/**").permitAll()
	            .requestMatchers("/users/**").permitAll() // allow all user APIs
	            .anyRequest().permitAll() // everything else also public
	        );
	    return http.build();
	}

}
