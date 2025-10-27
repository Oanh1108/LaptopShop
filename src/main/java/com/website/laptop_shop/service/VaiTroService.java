package com.website.laptop_shop.service;

import java.util.List;

import com.website.laptop_shop.entities.VaiTro;

public interface VaiTroService {
    public List<VaiTro> findAllVaiTro();
    public VaiTro findByTenVaiTro(String tenVaiTro);
}
