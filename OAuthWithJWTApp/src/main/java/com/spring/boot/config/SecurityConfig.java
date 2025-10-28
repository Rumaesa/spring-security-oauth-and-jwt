package com.spring.boot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.spring.boot.security.JwtAuthFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	private final JwtAuthFilter jwtAuthFilter;

    public SecurityConfig(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }
    
//	@Bean
//	public SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
//		http
//		.csrf(csrf -> csrf.disable())
//		.authorizeHttpRequests(auth -> auth.requestMatchers("/","/login","/home", "/oauth2/**").permitAll()
//		.anyRequest().authenticated())
//		.formLogin(form -> form
//                .loginPage("/login")           // optional: your custom login page
//                .loginProcessingUrl("/login")
//                .defaultSuccessUrl("/home", true)  // redirect after login
//                .permitAll()
//            )
//         .oauth2Login(oauth2 -> oauth2
//                .loginPage("/login")           // reuse same login page for OAuth2
//                .defaultSuccessUrl("/home", true)
//            );
//		
//		return http.build();
//	}
	
	@Bean
    public SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                    .requestMatchers("/", "/home", "/oauth2/**").permitAll()
                    .anyRequest().authenticated()
            )
            .formLogin(Customizer.withDefaults()) // uses default login page
            .oauth2Login(oauth2 -> oauth2
                    .defaultSuccessUrl("/home", true))
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));;
        
        http.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
	
	@Bean
	public PasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	}
}
