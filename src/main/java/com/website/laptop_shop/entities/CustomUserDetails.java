package com.website.laptop_shop.entities;

import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class CustomUserDetails implements UserDetails {
    private NguoiDung nguoiDung;
    private Collection<? extends GrantedAuthority> authorities;
    

    public CustomUserDetails() {
    }

    
    public CustomUserDetails(NguoiDung nguoiDung, Collection<? extends GrantedAuthority> authorities) {
        this.nguoiDung = nguoiDung;
        this.authorities = authorities;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return nguoiDung.getPassword();
    }

    @Override
    public String getUsername() {
        return nguoiDung.getEmail();
    }

}
