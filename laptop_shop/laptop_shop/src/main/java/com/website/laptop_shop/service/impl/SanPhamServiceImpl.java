package com.website.laptop_shop.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.website.laptop_shop.entities.DanhMuc;
import com.website.laptop_shop.entities.SanPham;
import com.website.laptop_shop.repository.DanhMucRepository;
import com.website.laptop_shop.repository.SanPhamRepository;
import com.website.laptop_shop.service.SanPhamService;

@Service
public class SanPhamServiceImpl implements SanPhamService {
	@Autowired
	SanPhamRepository sanPhamRepository;

	@Autowired
    DanhMucRepository danhMucRepository;

	@Override
	public List<SanPham> getSanPhams() {
        return sanPhamRepository.findAll();
    }

	@Override
	public SanPham getSanPham(Long id) {
		return sanPhamRepository.findById(id).orElse(null);
	}

	@Override
	public SanPham createSanPham(SanPham sanPham) {
		if (sanPham.getDanhMuc() != null && sanPham.getDanhMuc().getId() != 0) {
            DanhMuc danhMuc = danhMucRepository.findById(sanPham.getDanhMuc().getId())
                               .orElseThrow(() -> new RuntimeException("Danh mục không tồn tại"));
            sanPham.setDanhMuc(danhMuc);
        }
        return sanPhamRepository.save(sanPham);
	}

	@Override
	public SanPham updateSanPham(SanPham sanPham)
	{
		return sanPhamRepository.save(sanPham);
	}

	@Override
	public String deleteSanPham(Long id) {
		sanPhamRepository.deleteById(id);
		return "User deleted";
	}

	// Tìm kiếm sản phẩm theo tên
    public List<SanPham> searchSanPhamByName(String tenSanPham) {
        // Tìm kiếm sản phẩm theo tên (sử dụng phương thức trong repository)
        return sanPhamRepository.findByTenSanPhamContainingIgnoreCase(tenSanPham);
    }

}
