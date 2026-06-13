package com.store.bikestore.config;

import java.io.IOException;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import com.store.bikestore.security.JwtFilterChain;
import com.store.bikestore.security.Oauth2SuccessHandler;
import com.store.bikestore.utility.RoleType;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
@Slf4j
public class SecurityConfig {
	
	private final JwtFilterChain jwtFilterChain;
	
	private final Oauth2SuccessHandler oAuth2SuccessHandler;
	
	private final HandlerExceptionResolver handlerExceptionResolver;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
		
		httpSecurity
		.sessionManagement(sessionManagement -> sessionManagement.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.authorizeHttpRequests(authPath->authPath
				.requestMatchers("/","/auth/**","/login").permitAll()
				.requestMatchers("/stores/all").permitAll()
				.requestMatchers("/staff").hasAnyRole(RoleType.ADMIN.name(), RoleType.MANAGER.name())
				.requestMatchers("/order").hasAnyRole(RoleType.ADMIN.name(), RoleType.MANAGER.name())
				.requestMatchers("/orderItems").hasAnyRole(RoleType.ADMIN.name(),RoleType.MANAGER.name(),RoleType.STAFF.name())
				.anyRequest().authenticated())
				.csrf(csrf -> csrf.disable())
				
				
//		.formLogin(Customizer.withDefaults());
		.addFilterBefore(jwtFilterChain, UsernamePasswordAuthenticationFilter.class)
		.oauth2Login(oauth2 -> oauth2.failureHandler((request,response,exception)->{
			log.error("OAuth2 error : {}", exception.getMessage());
			handlerExceptionResolver.resolveException(request, response, null, exception);
		})
				.successHandler(oAuth2SuccessHandler)
				)
		.exceptionHandling(exception -> exception.accessDeniedHandler((request, response, accessDeniedException) -> {
			handlerExceptionResolver.resolveException(request, response, null, accessDeniedException);
		}))
			
		
		;
		return httpSecurity.build();
			
	}
	
	
	
//	@Bean
//	public UserDetailsService userDetailsService() {
//		UserDetails user1 = User
//					.withUsername("admin")
//					.password(passwordEncoder().encode("pass"))
//					.roles("ADMIN")
//					.build();
//		
//		UserDetails user2 = User
//				.withUsername("employee")
//				.password(passwordEncoder().encode("password"))
//				.roles("EMPLOYEE")
//				.build();
//		
//		return new InMemoryUserDetailsManager(user1, user2);
//	}
}
