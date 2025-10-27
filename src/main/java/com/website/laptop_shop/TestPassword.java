package com.website.laptop_shop;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class TestPassword {
    public static void main(String[] args) {
        // Tạo một đối tượng BCryptPasswordEncoder
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        
        // Mật khẩu gốc mà bạn muốn mã hóa
        String rawPassword = "123456"; // Thay đổi mật khẩu này theo ý muốn
        
        // Mã hóa mật khẩu
        String encodedPassword = passwordEncoder.encode(rawPassword);
        
        // In ra mật khẩu đã mã hóa
        System.out.println("Mật khẩu đã mã hóa: " + encodedPassword);
    
    }
}
