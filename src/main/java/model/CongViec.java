package model;

import javax.persistence.*;
import java.io.Serializable;
import java.sql.Date;
import java.util.Objects;

@Entity
@Table(name = "CONG_VIEC")
@IdClass(CongViec.CongViecId.class) // Khai báo dùng cái Class gói Khóa chính ở dưới
public class CongViec {

    @Id // Khóa chính 1
    @Column(name = "SoCMND", length = 15)
    private String soCMND;

    @Id // Khóa chính 2
    @Column(name = "NgayVaoCongTy")
    private Date ngayVaoCongTy;

    // CHÚ Ý: Đã bỏ @Id ở đây vì nó chỉ là cột bình thường
    @Column(name = "MaNganh", length = 20)
    private String maNganh;

    @Column(name = "TenCongViec", length = 100)
    private String tenCongViec;

    @Column(name = "TenCongTy", length = 100)
    private String tenCongTy;

    @Column(name = "DiaChiCongTy", length = 200)
    private String diaChiCongTy;

    @Column(name = "ThoiGianLamViec")
    private Integer thoiGianLamViec;

    // Constructor rỗng
    public CongViec() {}

    // Constructor đầy đủ
    public CongViec(String soCMND, Date ngayVaoCongTy, String maNganh, String tenCongViec, String tenCongTy, String diaChiCongTy, Integer thoiGianLamViec) {
        this.soCMND = soCMND;
        this.ngayVaoCongTy = ngayVaoCongTy;
        this.maNganh = maNganh;
        this.tenCongViec = tenCongViec;
        this.tenCongTy = tenCongTy;
        this.diaChiCongTy = diaChiCongTy;
        this.thoiGianLamViec = thoiGianLamViec;
    }

    // --- Getter và Setter ---
    public String getSoCMND() { return soCMND; }
    public void setSoCMND(String soCMND) { this.soCMND = soCMND; }

    public Date getNgayVaoCongTy() { return ngayVaoCongTy; }
    public void setNgayVaoCongTy(Date ngayVaoCongTy) { this.ngayVaoCongTy = ngayVaoCongTy; }

    public String getMaNganh() { return maNganh; }
    public void setMaNganh(String maNganh) { this.maNganh = maNganh; }

    public String getTenCongViec() { return tenCongViec; }
    public void setTenCongViec(String tenCongViec) { this.tenCongViec = tenCongViec; }

    public String getTenCongTy() { return tenCongTy; }
    public void setTenCongTy(String tenCongTy) { this.tenCongTy = tenCongTy; }

    public String getDiaChiCongTy() { return diaChiCongTy; }
    public void setDiaChiCongTy(String diaChiCongTy) { this.diaChiCongTy = diaChiCongTy; }

    public Integer getThoiGianLamViec() { return thoiGianLamViec; }
    public void setThoiGianLamViec(Integer thoiGianLamViec) { this.thoiGianLamViec = thoiGianLamViec; }


    // =========================================================
    // CLASS GÓI KHÓA CHÍNH (Chỉ còn đúng 2 biến SoCMND và NgayVaoCongTy)
    // =========================================================
    public static class CongViecId implements Serializable {
        private String soCMND;
        private Date ngayVaoCongTy;

        public CongViecId() {}

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            CongViecId that = (CongViecId) o;
            return Objects.equals(soCMND, that.soCMND) &&
                    Objects.equals(ngayVaoCongTy, that.ngayVaoCongTy);
        }

        @Override
        public int hashCode() {
            return Objects.hash(soCMND, ngayVaoCongTy);
        }
    }
}