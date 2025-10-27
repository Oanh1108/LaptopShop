package com.website.laptop_shop.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.website.laptop_shop.entities.NguoiDung;

@Repository
public interface NguoiDungRepository extends JpaRepository <NguoiDung, Long>{
    NguoiDung findByEmail(String email);
    List<NguoiDung> findByHoTenContainingIgnoreCase(String hoTen);
}
