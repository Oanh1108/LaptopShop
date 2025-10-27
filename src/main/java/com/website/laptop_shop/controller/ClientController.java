package com.website.laptop_shop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class ClientController {
    @GetMapping("/trangchu")
    public String viewTrangChuPage() {
        return "client/TrangChu";
    }

    @GetMapping("/danhmuc/{id}")
    public String viewDanhMucPage1(@PathVariable Long id) {
        return "client/DanhMuc" + id;
    }

    @GetMapping("/lienhe")
    public String viewLienHePage() {
        return "client/LienHe";
    }

    @GetMapping("/mienphivanchuyen")
    public String viewMienPhiVanChuyenPage() {
        return "client/MienPhiVanChuyen";
    }

    @GetMapping("/baohanhtannoi")
    public String viewBaoHanhTanNoiPage() {
        return "client/BaoHanhTanNoi";
    }
    
}
