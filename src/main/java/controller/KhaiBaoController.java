package controller;

import dao.KhaiBaoDAO;
import model.SinhVien;
import model.TotNghiep;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.sql.Date;

@Controller
public class KhaiBaoController {

    @Autowired
    private KhaiBaoDAO khaiBaoDAO;

    // Hiển thị form và đổ dữ liệu ComboBox (Yêu cầu 2.2)
    @GetMapping("/nhap-thong-tin")
    public String showForm(Model model) {
        model.addAttribute("listTruong", khaiBaoDAO.getListTruong());
        model.addAttribute("listNganh", khaiBaoDAO.getListNganh());
        return "khai-bao"; // Trả về file khai-bao.jsp
    }

    // Xử lý khi nhấn nút Submit
    @PostMapping("/nhap-thong-tin")
    public String saveKhaiBao(
            @RequestParam("soCMND") String soCMND,
            @RequestParam("hoTen") String hoTen,
            @RequestParam("email") String email,
            @RequestParam("soDT") String soDT,
            @RequestParam("diaChi") String diaChi,
            @RequestParam("maTruong") String maTruong,
            @RequestParam("maNganh") String maNganh,
            @RequestParam("ngayTN") String ngayTN,
            Model model) {

        // Yêu cầu 2.3 & 2.4: Validate bắt buộc nhập và ngày tháng
        if (soCMND.isEmpty() || maTruong.isEmpty() || maNganh.isEmpty() || ngayTN.isEmpty()) {
            model.addAttribute("message", "Lỗi: Vui lòng nhập đầy đủ CMND, Trường, Ngành và Ngày TN!");
            return showForm(model);
        }

        try {
            // Mapping dữ liệu
            SinhVien sv = new SinhVien();
            sv.setSoCMND(soCMND); sv.setHoTen(hoTen); sv.setEmail(email); sv.setSoDT(soDT); sv.setDiaChi(diaChi);

            TotNghiep tn = new TotNghiep();
            tn.setSoCMND(soCMND); tn.setMaTruong(maTruong); tn.setMaNganh(maNganh);
            tn.setNgayTN(Date.valueOf(ngayTN)); // Ép kiểu ngày hợp lệ

            // Lưu vào DB (Yêu cầu 2.1)
            khaiBaoDAO.insertKhaiBao(sv, tn);
            model.addAttribute("message", "Thêm dữ liệu khai báo thành công rực rỡ!");

        } catch (Exception e) {
            model.addAttribute("message", "Lỗi CSDL: " + e.getMessage());
        }

        return showForm(model);
    }

}