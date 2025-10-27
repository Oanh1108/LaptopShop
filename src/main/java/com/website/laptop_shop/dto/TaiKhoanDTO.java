package com.website.laptop_shop.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import org.hibernate.validator.constraints.Length;
import com.website.laptop_shop.entities.VaiTro;
import java.util.List;
import java.util.Set;

public class TaiKhoanDTO {
    private Long id;

    @NotEmpty(message = "Phải nhập địa chỉ email")
    @Email(message = "Phải nhập đúng địa chỉ email")
    private String email;

    @Length(min = 8, max = 32, message = "Mật khẩu phải dài từ 8 đến 32 ký tự")
    private String password;

    @NotEmpty(message = "Họ tên không được trống")
    private String hoTen;

    @NotEmpty(message = "Số điện thoại không được trống")
    private String soDienThoai;

    @NotEmpty(message = "Địa chỉ không được trống")
    private String diaChi;

    private String confirmPassword; // Kiểm tra khớp mật khẩu

    private Set<VaiTro> vaiTro;

    // Getters và Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public Set<VaiTro> getVaiTro() {
		return vaiTro;
	}

	public void setVaiTro(Set<VaiTro> vaiTro) {
		this.vaiTro = vaiTro;
	}
}
