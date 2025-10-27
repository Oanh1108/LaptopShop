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

import com.website.laptop_shop.entities.DanhMuc;
import com.website.laptop_shop.entities.SanPham;
import com.website.laptop_shop.service.DanhMucService;
import com.website.laptop_shop.service.SanPhamService;

@RestController
@RequestMapping("api/danhmucs")
public class DanhMucApi {
    @Autowired
    DanhMucService danhMucService;

    @GetMapping
    public List<DanhMuc> getDanhMucs()
    {
        return danhMucService.getDanhMucs();
    }

    @GetMapping("/{id}")
    public DanhMuc getDanhMuc(@PathVariable Long id) {
        return danhMucService.getDanhMuc(id);
    }

    @PostMapping()
    public DanhMuc createDanhMuc(@RequestBody DanhMuc danhMuc) {
        return danhMucService.createDanhMuc(danhMuc);
    }

    @PutMapping("/{id}")
    public DanhMuc updateDanhMuc(@PathVariable Long id, @RequestBody DanhMuc danhMuc) {
        danhMuc.setId(id);
        return danhMucService.updateDanhMuc(danhMuc);
    }

    @DeleteMapping("/{id}")
    public String deleteDanhMuc(@PathVariable Long id)
    {
        return danhMucService.deleteDanhMuc(id);
    }
}
