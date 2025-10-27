package com.website.laptop_shop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.website.laptop_shop.entities.DanhMuc;

@Repository
public interface DanhMucRepository extends JpaRepository <DanhMuc, Long>{

}
