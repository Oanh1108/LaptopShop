package com.website.laptop_shop.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.website.laptop_shop.entities.VaiTro;
import com.website.laptop_shop.entities.SanPham;
import com.website.laptop_shop.service.VaiTroService;
import com.website.laptop_shop.service.SanPhamService;

@RestController
@RequestMapping("api/vaitros")
public class VaiTroApi {
    @Autowired
    VaiTroService vaiTroService;

    @GetMapping
    public List<VaiTro> getVaiTros()
    {
        return vaiTroService.findAllVaiTro();
    }

    @GetMapping("/{name}")
    public VaiTro getVaiTro(@PathVariable String name) {
        return vaiTroService.findByTenVaiTro(name);
    }

}
