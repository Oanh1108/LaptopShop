package com.website.laptop_shop.service;

import org.springframework.data.domain.Page;
import java.util.List;

import com.website.laptop_shop.entities.SanPham;

public interface SanPhamService {
    List<SanPham> getSanPhams();
    SanPham getSanPham(Long id);
    SanPham createSanPham(SanPham sanPham);
    SanPham updateSanPham(SanPham sanPham);
    String deleteSanPham(Long id);
    List<SanPham> searchSanPhamByName(String tenSanPham);

}


