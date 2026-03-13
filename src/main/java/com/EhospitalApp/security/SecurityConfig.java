package com.EhospitalApp.security;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import java.util.Arrays;
import java.util.Collections;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.EhospitalApp.service.JWTService;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.beans.factory.annotation.Autowired;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;
    
    @Autowired
    private JWTService jwtService;

    @Autowired
    private OtpAuthenticationProvider otpAuthenticationProvider;
    
    @Autowired
    private RateLimitingFilter rateLimitingFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, AuthenticationConfiguration authConfig) throws Exception {

        AuthenticationManager authenticationManager = authConfig.getAuthenticationManager();

        http.csrf(csrf -> csrf.disable())
            .cors() 
            .and()
            .authorizeHttpRequests(auth -> auth
            	    .requestMatchers(
            	        "/login",
            	        "/swagger-ui/**",
            	        "/v3/api-docs/**",
            	        "/swagger-resources/**",
            	        "/webjars/**",
            	        "/swagger-ui.html",
            	        "/new-patient/register",
            	        "/new-patient/send-otp",
            	        "/send-otp/mobile",
            	        "/resend",          	
            	        "/send-otp/uhid",
            	        "/send-otp/mobile-uhid",
            	        "/api/appointment/**",
            	        "/api/corelab/**",
            	        "/api/billing/**",
            	        "/patient-discharge/**",
            	        "/api/prescriptions/**",
            	        "/api/patient/**",
            	        "/auth/**",
            	        "/api/appointment/followup/**",
            	        "/Patient/**",
            	        "/api/lgd/**",
            	       // "/lab-reports/patient_all_reports",
            	        "/lab-reports/download_report",
            	        "/api/patient/admissionsTest",
            	        "/validate-existing",
            	        "/send-otp-existing"
            	        
            	        
            	        //"/lab-reports/**"
            	                    	                	        
            	        
            	    ).permitAll()
            	    .anyRequest().authenticated()
            	)
            .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .exceptionHandling(ex -> ex.authenticationEntryPoint((request, response, authException) -> {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, authException.getMessage());
            }))
            .authenticationProvider(otpAuthenticationProvider)
            .addFilterBefore(otpAuthenticationFilter(authenticationManager, jwtService), UsernamePasswordAuthenticationFilter.class)
            .addFilterBefore(rateLimitingFilter, UsernamePasswordAuthenticationFilter.class)
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
;

           
        return http.build();
    }
    
    @Bean
    public OtpAuthenticationFilter otpAuthenticationFilter(AuthenticationManager authenticationManager,
                                                           JWTService jwtService) {
        return new OtpAuthenticationFilter(authenticationManager, jwtService);
    }

    
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        configuration.addAllowedOriginPattern("*");
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }
    

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
