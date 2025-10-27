package com.website.laptop_shop.service;

import java.util.Collection;
import java.util.HashSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.website.laptop_shop.entities.CustomUserDetails;
import com.website.laptop_shop.entities.NguoiDung;
import com.website.laptop_shop.entities.VaiTro;

import jakarta.transaction.Transactional;

@Service
public class CustomUserDetailService implements UserDetailsService {

    @Autowired
    @Lazy
    private NguoiDungService nguoiDungService;

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        NguoiDung nguoiDung = nguoiDungService.findByEmail(email);
        if (nguoiDung == null) {
           throw new UsernameNotFoundException("Sai thông tin");
        }

        Collection<GrantedAuthority> grantedAuthoritySet = new HashSet<>();

        for (VaiTro role : nguoiDung.getVaiTro()) {
            grantedAuthoritySet.add(new SimpleGrantedAuthority(role.getTenVaiTro()));
        }
    return new CustomUserDetails(nguoiDung, grantedAuthoritySet);

}
}
