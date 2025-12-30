package com.learn.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Security configuration
 * 
 * C# Equivalent:
 * public class Startup {
 *     public void ConfigureServices(IServiceCollection services) {
 *         services.AddAuthentication("Basic")
 *             .AddScheme<BasicAuthenticationOptions, BasicAuthenticationHandler>("Basic", null);
 *         services.AddAuthorization();
 *     }
 *     
 *     public void Configure(IApplicationBuilder app) {
 *         app.UseAuthentication();
 *         app.UseAuthorization();
 *     }
 * }
 */
@Configuration  // C#: Configuration class
@EnableWebSecurity  // C#: services.AddAuthentication() and services.AddAuthorization()
public class SecurityConfig {
    
    /**
     * Security filter chain configuration
     * C#: app.UseAuthentication() and app.UseAuthorization() in middleware pipeline
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/public/**").permitAll()  // C#: [AllowAnonymous]
                .requestMatchers("/actuator/health").permitAll()  // Health check endpoint
                .anyRequest().authenticated()  // C#: [Authorize] on controllers
            )
            .httpBasic();  // C#: Basic authentication scheme
            // .formLogin() for form-based login
            // .oauth2Login() for OAuth2
        
        return http.build();
    }
    
    /**
     * Password encoder (C#: IPasswordHasher<T>)
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();  // C#: PasswordHasher<User>
    }
    
    /**
     * In-memory user details service (for demo)
     * C#: Configure test users or use Identity framework
     */
    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.builder()
            .username("user")
            .password(passwordEncoder().encode("password"))  // C#: Password hashing
            .roles("USER")
            .build();
        
        UserDetails admin = User.builder()
            .username("admin")
            .password(passwordEncoder().encode("admin"))
            .roles("ADMIN", "USER")
            .build();
        
        return new InMemoryUserDetailsManager(user, admin);  // C#: Configure test users
    }
}

