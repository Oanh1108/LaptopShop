package com.website.laptop_shop.service;

import java.util.List;

import com.website.laptop_shop.dto.TaiKhoanDTO;
import com.website.laptop_shop.entities.NguoiDung;

public interface NguoiDungService {
    List<NguoiDung> getNguoiDungs();
    NguoiDung getNguoiDung(Long id);
    // NguoiDung createNguoiDung(NguoiDung nguoiDung);
    public NguoiDung createNguoiDung(TaiKhoanDTO taiKhoanDTO);
    // NguoiDung updateNguoiDung(NguoiDung nguoiDung);
    public NguoiDung updateNguoiDung(Long id, TaiKhoanDTO taiKhoanDTO);
    String deleteNguoiDung(Long id);
    public List<NguoiDung> searchNguoiDungByName(String hoTen);

    NguoiDung findByEmail(String email);
}
