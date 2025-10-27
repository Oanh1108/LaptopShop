package com.website.laptop_shop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.website.laptop_shop.entities.NguoiDung;
import com.website.laptop_shop.service.NguoiDungService;


@Controller
public class AdminController {
    @Autowired
    private NguoiDungService nguoiDungService;

    @GetMapping("/admin/xinChao")
    public String viewAdminPage() {
        return "admin/trangAdmin";
    }

    @GetMapping("/admin/quanLySanPham")
    public String viewSanPhamPage() {
        return "admin/quanLySanPham";
    }

    @GetMapping("/admin/quanLyTaiKhoan")
    public String viewTaiKhoanPage() {
        return "admin/quanLyTaiKhoan";
    }
    
    @GetMapping("/admin/quanLyDanhMuc")
    public String viewDanhMucPage() {
        return "admin/quanLyDanhMuc";
    }

    @GetMapping("/admin/quanLyNhanHieu")
    public String viewNhanHieuPage() {
        return "admin/quanLyNhanHieu";
    }

    @GetMapping("/admin/profile")
public String viewProfilePage(Model model) {
    // Lấy tên người dùng từ SecurityContext
    String email = SecurityContextHolder.getContext().getAuthentication().getName();
    
    // Lấy thông tin người dùng từ dịch vụ
    NguoiDung nguoidung = nguoiDungService.findByEmail(email);
    
    // Thêm đối tượng người dùng vào mô hình
    model.addAttribute("nguoidung", nguoidung);
    return "admin/profile";
}
    
}
