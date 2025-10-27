package com.website.laptop_shop.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.website.laptop_shop.entities.SanPham;
import java.util.List;

@Repository
public interface SanPhamRepository extends JpaRepository<SanPham, Long> {
    // Tìm sản phẩm theo tên (chấp nhận chữ hoa, chữ thường)
    List<SanPham> findByTenSanPhamContainingIgnoreCase(String tenSanPham);
}


