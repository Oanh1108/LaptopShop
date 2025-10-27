package com.website.laptop_shop.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.website.laptop_shop.entities.HangSanXuat;

@Repository
public interface HangSanXuatRepository extends JpaRepository<HangSanXuat, Long> {
    List<HangSanXuat> findByTenHangSanXuatContaining(String name);
}
