package com.website.laptop_shop.service;

import java.util.List;

import com.website.laptop_shop.entities.DanhMuc;

public interface DanhMucService {
    List<DanhMuc> getDanhMucs();
    DanhMuc getDanhMuc(Long id);
    DanhMuc createDanhMuc(DanhMuc danhMuc);
    DanhMuc updateDanhMuc(DanhMuc danhMuc);
    String deleteDanhMuc(Long id);
}
