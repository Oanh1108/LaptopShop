package com.website.laptop_shop.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.website.laptop_shop.service.CustomUserDetailService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private CustomUserDetailService customUserDetailsService;

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
            .authorizeHttpRequests((auth) -> auth
                .requestMatchers("/*").permitAll()
                .requestMatchers("/trangchu").permitAll()  // Trang người dùng
                .requestMatchers("/admin/**").hasAuthority("ROLE_ADMIN")  // Trang quản trị
                .anyRequest().authenticated())
            .formLogin(login -> login
                .loginPage("/logon")
                .loginProcessingUrl("/logon")
                .usernameParameter("email") // Thay đổi từ username thành email
                .passwordParameter("password")
                .successHandler((request, response, authentication) -> {
                    // Kiểm tra vai trò của người dùng
                    boolean isAdmin = authentication.getAuthorities().stream()
                        .anyMatch(grantedAuthority -> grantedAuthority.getAuthority().equals("ROLE_ADMIN"));
                    
                    if (isAdmin) {
                        response.sendRedirect("/admin/xinChao"); // Đường dẫn cho admin
                    } else {
                        response.sendRedirect("/trangchu"); // Đường dẫn cho người dùng thường
                    }
                })
                .failureUrl("/logon?error=true") // Đường dẫn khi đăng nhập thất bại
            )
            .logout(logout -> logout
                .logoutUrl("/admin-logout")
                .logoutSuccessUrl("/logon")
            );

        return http.build();
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}