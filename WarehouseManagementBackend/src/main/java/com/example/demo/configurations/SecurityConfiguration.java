package com.example.demo.configurations;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.context.SecurityContextPersistenceFilter;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.demo.services.UserService;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

	@Autowired
	private UserService userService;

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
		return configuration.getAuthenticationManager();
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
		return httpSecurity
				.addFilterBefore(debugFilter(), SecurityContextPersistenceFilter.class)
				.cors(c -> c.disable())
				.csrf(c -> c.disable()).authorizeHttpRequests(auth -> 
				auth
				.requestMatchers("/", "/assets/**", "/wms_sem4/**").permitAll())
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))
				.exceptionHandling(ex -> {
					ex.authenticationEntryPoint((request, response, exAuth) -> {
						response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
						response.setContentType("application/json");
						response.getWriter().write("""
								    {
								      "error": "Authentication required"
								    }
								""");
					}).accessDeniedHandler((request, response, exDenied) -> {
						response.setStatus(HttpServletResponse.SC_FORBIDDEN);
						response.setContentType("application/json");
						response.getWriter().write("""
								    {
								      "error": "Access denied"
								    }
								""");
					});
				}).logout(logout -> logout.logoutUrl("/wms_sem4/users/logout").invalidateHttpSession(true)
						.deleteCookies("JSESSIONID").logoutSuccessHandler((req, res, auth) -> {
							res.setStatus(HttpServletResponse.SC_OK);
							res.setContentType("application/json");
							res.getWriter().write("""
									    {
									      "message": "Logout successful"
									    }
									""");
						}))
				.build();
	}

	@Bean
	public BCryptPasswordEncoder encoder() {
		return new BCryptPasswordEncoder();
	}

	public void configureGlobal(AuthenticationManagerBuilder builder) throws Exception {
		builder.userDetailsService(userService);
	}

	@Bean
	public Filter debugFilter() {
		return new OncePerRequestFilter() {
			@Override
			protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
					FilterChain filterChain) throws ServletException, IOException {

				System.out.println("INCOMING REQUEST: " + request.getMethod() + " " + request.getRequestURI());

				filterChain.doFilter(request, response);
			}
		};
	}

	@Bean
	public ApplicationRunner runner(ApplicationContext ctx) {
		return args -> {
			System.out.println("SECURITY CHAINS:");
			ctx.getBeansOfType(SecurityFilterChain.class).forEach((k, v) -> System.out.println(" - " + k));
		};
	}

}
