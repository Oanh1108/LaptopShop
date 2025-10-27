package com.website.laptop_shop.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.website.laptop_shop.entities.NguoiDung;
import com.website.laptop_shop.entities.VaiTro;

@Repository
public interface VaiTroRepository extends JpaRepository <VaiTro, Long>{

    VaiTro findByTenVaiTro(String tenVaiTro);

}
