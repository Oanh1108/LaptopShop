package com.website.laptop_shop.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.website.laptop_shop.entities.VaiTro;
import com.website.laptop_shop.entities.SanPham;
import com.website.laptop_shop.repository.VaiTroRepository;
import com.website.laptop_shop.repository.SanPhamRepository;
import com.website.laptop_shop.service.VaiTroService;

@Service
public class VaiTroServiceImpl implements VaiTroService {
    @Autowired
	VaiTroRepository vaiTroRepository;

	@Override
	public List<VaiTro> findAllVaiTro() {
		return vaiTroRepository.findAll();
	}

	@Override
	public VaiTro findByTenVaiTro(String tenVaiTro) {
		return vaiTroRepository.findByTenVaiTro(tenVaiTro);
	}
}
