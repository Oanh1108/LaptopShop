package com.website.laptop_shop.config;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {
    @GetMapping("/logon")
    public String logon() {
        return "admin/logon";
    }
    
}
