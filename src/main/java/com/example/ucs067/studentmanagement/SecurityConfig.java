package com.example.ucs067.studentmanagement;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import static org.springframework.security.config.Customizer.withDefaults;
@Configuration
public class SecurityConfig {
 @Bean public SecurityFilterChain filter(HttpSecurity http) throws Exception {
   http.csrf(c->c.disable()).authorizeHttpRequests(a->a.requestMatchers("/hello").permitAll().anyRequest().authenticated()).httpBasic(withDefaults());
   return http.build();
 }
 @Bean public UserDetailsService users(PasswordEncoder e){
   return new InMemoryUserDetailsManager(User.withUsername("admin").password(e.encode("admin123")).roles("ADMIN").build());
 }
 @Bean public PasswordEncoder encoder(){ return new BCryptPasswordEncoder(); }
}
