package controller;

import dao.KhaiBaoDAO;
import model.SinhVien;
import model.KetQuaTimKiem; // Bắt buộc phải import cái này cho Form 2
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List; // Bắt buộc phải import cái này để dùng List

@Controller
public class QuanLyController {

    @Autowired
    private KhaiBaoDAO khaiBaoDAO;

    // ==========================================
    // 1. CÁC HÀM XỬ LÝ TÌM KIẾM
    // ==========================================

    // Hàm xử lý cho Form 1 (Tìm kiếm cơ bản)
    @GetMapping("/tim-kiem-1")
    public String timKiemCoBan(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            String tuKhoaChuan = keyword.trim(); // .trim() giúp tự xóa khoảng trắng dư thừa
            List<SinhVien> listSV = khaiBaoDAO.searchSinhVienCoBan(tuKhoaChuan);
            if (listSV.isEmpty()) {
                model.addAttribute("message", "Không tìm thấy sinh viên nào!");
            } else {
                model.addAttribute("listSV", listSV);
            }
            model.addAttribute("tuKhoa", tuKhoaChuan);
        }
        return "tim-kiem-1";
    }

    // Hàm xử lý cho Form 2 (Tìm kiếm nâng cao)
    @GetMapping("/tim-kiem-2")
    public String timKiemNangCao(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            String tuKhoaChuan = keyword.trim(); // Chống lỗi người dùng gõ phím cách ở đầu
            List<KetQuaTimKiem> listSV = khaiBaoDAO.searchSinhVienNangCao(tuKhoaChuan);

            if (listSV.isEmpty()) {
                model.addAttribute("message", "Không tìm thấy sinh viên hoặc sinh viên này chưa có dữ liệu tốt nghiệp!");
            } else {
                model.addAttribute("listSVNangCao", listSV);
            }
            model.addAttribute("tuKhoa", tuKhoaChuan);
        }
        return "tim-kiem-2";
    }


    // ==========================================
    // 2. CÁC HÀM XỬ LÝ SỬA / XÓA (Cũ của ông)
    // ==========================================

    // Khi bấm nút "Xóa", nó chạy vào đây rồi quay ngược lại trang tìm kiếm 1
    @GetMapping("/xoa-sinh-vien")
    public String xoaSinhVien(@RequestParam("soCMND") String soCMND) {
        khaiBaoDAO.deleteSinhVien(soCMND);
        return "redirect:/tim-kiem-1?keyword=";
    }

    // Khi bấm nút "Sửa", nó lôi dữ liệu cũ lên form
    @GetMapping("/sua-sinh-vien")
    public String hienThiFormSua(@RequestParam("soCMND") String soCMND, Model model) {
        SinhVien sv = khaiBaoDAO.getSinhVienByCMND(soCMND);
        model.addAttribute("sv", sv);
        return "sua-sinh-vien";
    }

    // Khi sửa xong và bấm Submit, nó cập nhật DB rồi quay về trang tìm kiếm 1
    @PostMapping("/sua-sinh-vien")
    public String luuSuaSinhVien(
            @RequestParam("soCMND") String soCMND,
            @RequestParam("hoTen") String hoTen,
            @RequestParam("email") String email,
            @RequestParam("soDT") String soDT,
            @RequestParam("diaChi") String diaChi) {

        // Gói dữ liệu vào đối tượng
        SinhVien sv = new SinhVien();
        sv.setSoCMND(soCMND);
        sv.setHoTen(hoTen);
        sv.setEmail(email);
        sv.setSoDT(soDT);
        sv.setDiaChi(diaChi);

        // Lưu xuống DB
        khaiBaoDAO.updateSinhVien(sv);

        // Sửa xong thì tự động tìm kiếm lại người đó ở Form 1
        return "redirect:/tim-kiem-1?keyword=" + soCMND;
    }
}