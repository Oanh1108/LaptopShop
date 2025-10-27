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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.website.laptop_shop.dto.TaiKhoanDTO;
import com.website.laptop_shop.entities.NguoiDung;
import com.website.laptop_shop.entities.SanPham;
import com.website.laptop_shop.entities.VaiTro;
import com.website.laptop_shop.service.NguoiDungService;

@RestController
@RequestMapping("api/nguoidungs")
public class NguoiDungApi {
    @Autowired
    NguoiDungService nguoiDungService;

    @GetMapping
    public List<NguoiDung> getNguoiDungs()
    {
        return nguoiDungService.getNguoiDungs();
    }

    @GetMapping("/{id}")
    public NguoiDung getNguoiDung(@PathVariable Long id) {
        return nguoiDungService.getNguoiDung(id);
    }

    // @PostMapping()
    // public NguoiDung createNguoiDung(@RequestBody NguoiDung nguoiDung) {
    //     for (VaiTro vaiTro : nguoiDung.getVaiTro()) {
    //         vaiTro.getTenVaiTro(); // đảm bảo rằng tên vai trò được nạp
    //     }
    //     return nguoiDungService.createNguoiDung(nguoiDung);
    // }

    
    @PostMapping
    public NguoiDung createNguoiDung(@RequestBody TaiKhoanDTO taiKhoanDTO) {
        return nguoiDungService.createNguoiDung(taiKhoanDTO);
    }

    @PutMapping("/{id}")
    public NguoiDung updateNguoiDung(@PathVariable Long id, @RequestBody TaiKhoanDTO taiKhoanDTO) {
        return nguoiDungService.updateNguoiDung(id, taiKhoanDTO);
    }

    @DeleteMapping("/{id}")
    public String deleteNguoiDung(@PathVariable Long id)
    {
        return nguoiDungService.deleteNguoiDung(id);
    }

    @GetMapping("/search")
    public List<NguoiDung> searchNguoiDungByName(@RequestParam String hoTen) {
        return nguoiDungService.searchNguoiDungByName(hoTen);
    }
}
