package com.website.laptop_shop.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.website.laptop_shop.entities.HangSanXuat;
import com.website.laptop_shop.repository.HangSanXuatRepository;
import com.website.laptop_shop.service.HangSanXuatService;

@Service
@Transactional
public class HangSanXuatServiceImpl implements HangSanXuatService {

    @Autowired
    HangSanXuatRepository hangSanXuatRepository;

    @Override
    public List<HangSanXuat> getHangSanXuats(){
        return  hangSanXuatRepository.findAll();
    }

    @Override
    public HangSanXuat getHangSanXuat(Long id){
        return hangSanXuatRepository.findById(id).orElse(null);
    }
    
    @Override
    public HangSanXuat createHangSanXuat(HangSanXuat hangSanXuat){
        return  hangSanXuatRepository.save(hangSanXuat);
    }

    @Override
    public HangSanXuat updateHangSanXuat(HangSanXuat hangSanXuat){
        return  hangSanXuatRepository.save(hangSanXuat);
    }

    @Override
    public String deleteHangSanXuat(Long id){
        hangSanXuatRepository.deleteById(id);
        return "HangSanXuat deleted.";
    }

    public List<HangSanXuat> searchHangSanXuatByName(String name) {
        return hangSanXuatRepository.findByTenHangSanXuatContaining(name);
    }
}
