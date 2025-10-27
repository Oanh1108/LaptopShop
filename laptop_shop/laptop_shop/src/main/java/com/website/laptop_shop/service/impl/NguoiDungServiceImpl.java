package com.website.laptop_shop.service.impl;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.website.laptop_shop.dto.TaiKhoanDTO;
import com.website.laptop_shop.entities.NguoiDung;
import com.website.laptop_shop.entities.VaiTro;
import com.website.laptop_shop.repository.NguoiDungRepository;
import com.website.laptop_shop.repository.VaiTroRepository;
import com.website.laptop_shop.service.NguoiDungService;

@Service
public class NguoiDungServiceImpl implements NguoiDungService {
    @Autowired
	NguoiDungRepository nguoiDungRepository;

	@Autowired
	VaiTroRepository vaiTroRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public List<NguoiDung> getNguoiDungs() {
        return nguoiDungRepository.findAll();
    }

	@Override
	public NguoiDung getNguoiDung(Long id) {
		return nguoiDungRepository.findById(id).orElse(null);
	}

	// @Override
	// public NguoiDung createNguoiDung(NguoiDung nguoiDung) {
    // 	nguoiDung.setPassword(passwordEncoder.encode(nguoiDung.getPassword()));
	// 	return nguoiDungRepository.save(nguoiDung);
	// }

	@Override
    public NguoiDung createNguoiDung(TaiKhoanDTO taiKhoanDTO) {
        // Mã hóa mật khẩu
        String encodedPassword = passwordEncoder.encode(taiKhoanDTO.getPassword());

		// Gán vai trò mặc định nếu null
		Set<VaiTro> vaiTro = taiKhoanDTO.getVaiTro();
		if (vaiTro == null || vaiTro.isEmpty()) {
			VaiTro userRole = vaiTroRepository.findByTenVaiTro("ROLE_MEMBER");
			vaiTro = Set.of(userRole);
		}

        // Tạo đối tượng NguoiDung từ DTO
        NguoiDung nguoiDung = new NguoiDung();
        nguoiDung.setEmail(taiKhoanDTO.getEmail());
        nguoiDung.setHoTen(taiKhoanDTO.getHoTen());
        nguoiDung.setSoDienThoai(taiKhoanDTO.getSoDienThoai());
        nguoiDung.setDiaChi(taiKhoanDTO.getDiaChi());
        nguoiDung.setPassword(encodedPassword);
		nguoiDung.setVaiTro(vaiTro);

        // Lưu người dùng vào cơ sở dữ liệu
        return nguoiDungRepository.save(nguoiDung);
    }


	

	@Override
	public NguoiDung updateNguoiDung(Long id, TaiKhoanDTO taiKhoanDTO)
	{
		// Kiểm tra người dùng có tồn tại không
		NguoiDung existingNguoiDung = nguoiDungRepository.findById(id).orElse(null);
		if (existingNguoiDung == null) {
			throw new RuntimeException("Người dùng với ID " + id + " không tồn tại.");
		}
	
		// Cập nhật các trường được cung cấp trong DTO
		if (taiKhoanDTO.getEmail() != null) {
			existingNguoiDung.setEmail(taiKhoanDTO.getEmail());
		}

		if (taiKhoanDTO.getHoTen() != null) {
			existingNguoiDung.setHoTen(taiKhoanDTO.getHoTen());
		}
	
		if (taiKhoanDTO.getSoDienThoai() != null) {
			existingNguoiDung.setSoDienThoai(taiKhoanDTO.getSoDienThoai());
		}
	
		if (taiKhoanDTO.getDiaChi() != null) {
			existingNguoiDung.setDiaChi(taiKhoanDTO.getDiaChi());
		}
	
		if (taiKhoanDTO.getPassword() != null && !taiKhoanDTO.getPassword().isEmpty()) {
			// Mã hóa mật khẩu mới nếu được cung cấp
			existingNguoiDung.setPassword(passwordEncoder.encode(taiKhoanDTO.getPassword()));
		}
	
		if (taiKhoanDTO.getVaiTro() != null && !taiKhoanDTO.getVaiTro().isEmpty()) {
			// Cập nhật vai trò nếu được cung cấp
			existingNguoiDung.setVaiTro(taiKhoanDTO.getVaiTro());
		}
	
		// Lưu thay đổi vào cơ sở dữ liệu
		return nguoiDungRepository.save(existingNguoiDung);
	}

	@Override
	public String deleteNguoiDung(Long id) {
		nguoiDungRepository.deleteById(id);
		return "NguoiDung deleted";
	}

	@Override
	public List<NguoiDung> searchNguoiDungByName(String hoTen) {
		return nguoiDungRepository.findByHoTenContainingIgnoreCase(hoTen);
	}

    @Override
    public NguoiDung findByEmail(String email) {
		return nguoiDungRepository.findByEmail(email);
    }

}
