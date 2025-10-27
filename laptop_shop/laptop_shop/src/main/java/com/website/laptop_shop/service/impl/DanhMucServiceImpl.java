package com.website.laptop_shop.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.website.laptop_shop.entities.DanhMuc;
import com.website.laptop_shop.repository.DanhMucRepository;
import com.website.laptop_shop.service.DanhMucService;

@Service
public class DanhMucServiceImpl implements DanhMucService {
    @Autowired
	DanhMucRepository danhMucRepository;

	@Override
	public List<DanhMuc> getDanhMucs() {
        return danhMucRepository.findAll();
    }

	@Override
	public DanhMuc getDanhMuc(Long id) {
		return danhMucRepository.findById(id).orElse(null);
	}

	@Override
	public DanhMuc createDanhMuc(DanhMuc danhMuc) {
		return danhMucRepository.save(danhMuc);
	}

	@Override
	public DanhMuc updateDanhMuc(DanhMuc danhMuc)
	{
		return danhMucRepository.save(danhMuc);
	}

	@Override
	public String deleteDanhMuc(Long id) {
		danhMucRepository.deleteById(id);
		return "Danh mục đã xóa";
	}


}
