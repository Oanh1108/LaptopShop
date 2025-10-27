package com.website.laptop_shop.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.website.laptop_shop.entities.SanPham;
import com.website.laptop_shop.service.SanPhamService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("api/sanphams")
public class SanPhamApi {
    @Autowired
    SanPhamService sanPhamService;

    @GetMapping
    public List<SanPham> getSanPhams()
    {
        return sanPhamService.getSanPhams();
    }

    @GetMapping("/{id}")
    public SanPham getSanPham(@PathVariable Long id) {
        return sanPhamService.getSanPham(id);
    }

    @PostMapping()
    public SanPham createSanPham(@RequestBody SanPham sanPham) {
        return sanPhamService.createSanPham(sanPham);
    }

    @PutMapping("/{id}")
    public SanPham updateSanPham(@PathVariable Long id, @RequestBody SanPham sanPham) {
        sanPham.setId(id);
        return sanPhamService.updateSanPham(sanPham);
    }

    @DeleteMapping("/{id}")
    public String deleteSanPham(@PathVariable Long id)
    {
        return sanPhamService.deleteSanPham(id);
    }

    // API tìm kiếm sản phẩm theo tên
    @GetMapping("/search")
    public List<SanPham> searchSanPhamByName(@RequestParam String tenSanPham) {
        // Gọi service để tìm kiếm sản phẩm
        return sanPhamService.searchSanPhamByName(tenSanPham);
    }
    
    
    
}
