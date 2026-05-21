package dao;

import model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class KhaiBaoDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Lấy danh sách trường đổ vào ComboBox
    public List<Truong> getListTruong() {
        String sql = "SELECT * FROM TRUONG";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Truong.class));
    }

    // Lấy danh sách ngành đổ vào ComboBox
    public List<Nganh> getListNganh() {
        String sql = "SELECT * FROM NGHANH";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Nganh.class));
    }

    // Yêu cầu 2.1: Thêm dữ liệu vào Database (ĐÃ FIX LỖI DUPLICATE TẬN GỐC)
    public void insertKhaiBao(SinhVien sv, TotNghiep tn) {
        String sqlSV = "INSERT IGNORE INTO SINHVIEN (SoCMND, HoTen, Email, SoDT, DiaChi) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sqlSV, sv.getSoCMND(), sv.getHoTen(), sv.getEmail(), sv.getSoDT(), sv.getDiaChi());

        // Thêm IGNORE vào đây để nếu người dùng F5 web cũng không bị sập màn hình đỏ chót nữa
        String sqlTN = "INSERT IGNORE INTO TOT_NGHIEP (SoCMND, MaTruong, MaNganh, NgayTN) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sqlTN, tn.getSoCMND(), tn.getMaTruong(), tn.getMaNganh(), tn.getNgayTN());
    }

    // Yêu cầu 3 - Form 1: Tìm kiếm thông tin cơ bản
    public List<SinhVien> searchSinhVienCoBan(String keyword) {
        String sql = "SELECT * FROM SINHVIEN WHERE SoCMND LIKE ? OR HoTen LIKE ?";
        String searchPattern = "%" + keyword + "%";
        return jdbcTemplate.query(sql, new Object[]{searchPattern, searchPattern}, new BeanPropertyRowMapper<>(SinhVien.class));
    }

    // Yêu cầu 3 - Form 2: Tìm kiếm thông tin tốt nghiệp và việc làm
    public List<KetQuaTimKiem> searchSinhVienNangCao(String keyword) {
        // Dùng LEFT JOIN để lấy được cả sinh viên đã tốt nghiệp nhưng chưa đi làm (chưa có trong bảng CONG_VIEC)
        String sql = "SELECT sv.SoCMND, sv.HoTen, " +
                "tn.MaNganh AS maNganhTN, tn.MaTruong AS maTruongTN, " +
                "cv.MaNganh AS maNganhCTy, cv.TenCongTy, cv.ThoiGianLamViec " +
                "FROM SINHVIEN sv " +
                "JOIN TOT_NGHIEP tn ON sv.SoCMND = tn.SoCMND " +
                "LEFT JOIN CONG_VIEC cv ON sv.SoCMND = cv.SoCMND " +
                "WHERE sv.SoCMND LIKE ? OR sv.HoTen LIKE ?";

        String searchPattern = "%" + keyword + "%";

        return jdbcTemplate.query(sql, new Object[]{searchPattern, searchPattern}, new BeanPropertyRowMapper<>(KetQuaTimKiem.class));
    }

    // 1. Hàm XÓA (Phải xóa khóa ngoại ở bảng TOT_NGHIEP trước, rồi mới xóa ở SINHVIEN)
    public void deleteSinhVien(String soCMND) {
        String sqlTN = "DELETE FROM TOT_NGHIEP WHERE SoCMND = ?";
        jdbcTemplate.update(sqlTN, soCMND);

        String sqlSV = "DELETE FROM SINHVIEN WHERE SoCMND = ?";
        jdbcTemplate.update(sqlSV, soCMND);
    }

    // 2. Hàm lấy dữ liệu CŨ của sinh viên để đẩy lên form Sửa
    public SinhVien getSinhVienByCMND(String soCMND) {
        String sql = "SELECT * FROM SINHVIEN WHERE SoCMND = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{soCMND}, new BeanPropertyRowMapper<>(SinhVien.class));
    }

    // 3. Hàm UPDATE dữ liệu mới xuống Database
    public void updateSinhVien(SinhVien sv) {
        String sql = "UPDATE SINHVIEN SET HoTen = ?, Email = ?, SoDT = ?, DiaChi = ? WHERE SoCMND = ?";
        jdbcTemplate.update(sql, sv.getHoTen(), sv.getEmail(), sv.getSoDT(), sv.getDiaChi(), sv.getSoCMND());
    }
}