package com.scm.config;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.web.servlet.handler.HandlerMappingIntrospector;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


//import com.scm.entities.User;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	private OAuthenticationSuccessHandler successHandler;  
	
	@Autowired 
	private AuthFailureHandler authFailureHandler;
	
	@Bean
	public SecurityCustomUserDetailService getUserDetailService()
	{
		return new SecurityCustomUserDetailService();
	}
	
		
	@Bean
	public DaoAuthenticationProvider authenticationProvider ()
	{
		DaoAuthenticationProvider daoAuthenticationProvider=new DaoAuthenticationProvider();
		daoAuthenticationProvider.setUserDetailsService(this.getUserDetailService());
		daoAuthenticationProvider.setPasswordEncoder(this.passwordEncoder());
		return daoAuthenticationProvider;
	}
	@Bean
	public SecurityFilterChain securityFilterChain (HttpSecurity httpSecurity) throws Exception
	{
		httpSecurity.authorizeHttpRequests(authorize ->{
			authorize.requestMatchers("/user/**").authenticated();
			authorize.anyRequest().permitAll();
		}).authenticationProvider(this.authenticationProvider());
          		
		httpSecurity.csrf(csrf->
		{
			csrf.disable();
		}); 
		
		httpSecurity.formLogin(form ->{
			form.loginPage("/login")
			.loginProcessingUrl("/login")
			.defaultSuccessUrl("/user/dashboard")
			.failureUrl("/login?error=true");
			
			form.failureHandler(authFailureHandler);
		});
		
		
		
		httpSecurity.oauth2Login(oauth -> {
			oauth.loginPage("/login");
			oauth.successHandler(successHandler);
		});
		
		httpSecurity.logout(logout ->{
			logout.logoutUrl("/logout");
			logout.logoutSuccessUrl("/login?logout=true");
		});
		return httpSecurity.build();
	}
	
	@Bean
	public BCryptPasswordEncoder passwordEncoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	@Bean(name="mvcHandlerMappingIntrospector()")
	public HandlerMappingIntrospector handlerMappingIntrospector()
	{
		return new HandlerMappingIntrospector();
	}
}
