package com.website.laptop_shop.service;

import java.util.List;

import com.website.laptop_shop.entities.HangSanXuat;

public interface  HangSanXuatService {
    List<HangSanXuat> getHangSanXuats();
    HangSanXuat getHangSanXuat(Long id);
    HangSanXuat createHangSanXuat(HangSanXuat hangSanXuat);
    HangSanXuat updateHangSanXuat(HangSanXuat hangSanXuat);
    String deleteHangSanXuat(Long id);
    List<HangSanXuat> searchHangSanXuatByName(String name);
}
