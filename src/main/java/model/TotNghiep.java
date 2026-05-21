package model;

import javax.persistence.*;
import java.io.Serializable;
import java.sql.Date;
import java.util.Objects;

@Entity
@Table(name = "TOT_NGHIEP")
@IdClass(TotNghiep.TotNghiepId.class) // Khai báo dùng cái Class gói Khóa chính ở dưới
public class TotNghiep {

    @Id // Khóa chính 1
    @Column(name = "SoCMND", length = 15)
    private String soCMND;

    @Id // Khóa chính 2
    @Column(name = "MaTruong", length = 20)
    private String maTruong;

    @Id // Khóa chính 3
    @Column(name = "MaNganh", length = 20)
    private String maNganh;

    // --- CỘT MỚI BỔ SUNG ---
    @Column(name = "HeTN", length = 50)
    private String heTN;

    @Column(name = "NgayTN")
    private Date ngayTN;

    // --- CỘT MỚI BỔ SUNG ---
    @Column(name = "LoaiTN", length = 50)
    private String loaiTN;

    // Constructor rỗng
    public TotNghiep() {}

    // Constructor đầy đủ (Đã thêm HeTN và LoaiTN)
    public TotNghiep(String soCMND, String maTruong, String maNganh, String heTN, Date ngayTN, String loaiTN) {
        this.soCMND = soCMND;
        this.maTruong = maTruong;
        this.maNganh = maNganh;
        this.heTN = heTN;
        this.ngayTN = ngayTN;
        this.loaiTN = loaiTN;
    }

    // --- Trọn bộ Getter và Setter ---
    public String getSoCMND() { return soCMND; }
    public void setSoCMND(String soCMND) { this.soCMND = soCMND; }

    public String getMaTruong() { return maTruong; }
    public void setMaTruong(String maTruong) { this.maTruong = maTruong; }

    public String getMaNganh() { return maNganh; }
    public void setMaNganh(String maNganh) { this.maNganh = maNganh; }

    public String getHeTN() { return heTN; }
    public void setHeTN(String heTN) { this.heTN = heTN; }

    public Date getNgayTN() { return ngayTN; }
    public void setNgayTN(Date ngayTN) { this.ngayTN = ngayTN; }

    public String getLoaiTN() { return loaiTN; }
    public void setLoaiTN(String loaiTN) { this.loaiTN = loaiTN; }


    // =========================================================
    // CLASS GÓI 3 KHÓA CHÍNH (Vẫn giữ nguyên không thay đổi)
    // =========================================================
    public static class TotNghiepId implements Serializable {
        private String soCMND;
        private String maTruong;
        private String maNganh;

        public TotNghiepId() {}

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            TotNghiepId that = (TotNghiepId) o;
            return Objects.equals(soCMND, that.soCMND) &&
                    Objects.equals(maTruong, that.maTruong) &&
                    Objects.equals(maNganh, that.maNganh);
        }

        @Override
        public int hashCode() {
            return Objects.hash(soCMND, maTruong, maNganh);
        }
    }
}