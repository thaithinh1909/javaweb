package model;

public class KetQuaTimKiem {
    private String soCMND;
    private String hoTen;
    private String maNganhTN; // Mã ngành (tốt nghiệp)
    private String maTruongTN; // Mã trường (tốt nghiệp)
    private String maNganhCTy; // Mã ngành (công ty)
    private String tenCongTy;
    private Integer thoiGianLamViec;

    // Constructor rỗng
    public KetQuaTimKiem() {}

    // --- Getter và Setter ---
    public String getSoCMND() { return soCMND; }
    public void setSoCMND(String soCMND) { this.soCMND = soCMND; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getMaNganhTN() { return maNganhTN; }
    public void setMaNganhTN(String maNganhTN) { this.maNganhTN = maNganhTN; }

    public String getMaTruongTN() { return maTruongTN; }
    public void setMaTruongTN(String maTruongTN) { this.maTruongTN = maTruongTN; }

    public String getMaNganhCTy() { return maNganhCTy; }
    public void setMaNganhCTy(String maNganhCTy) { this.maNganhCTy = maNganhCTy; }

    public String getTenCongTy() { return tenCongTy; }
    public void setTenCongTy(String tenCongTy) { this.tenCongTy = tenCongTy; }

    public Integer getThoiGianLamViec() { return thoiGianLamViec; }
    public void setThoiGianLamViec(Integer thoiGianLamViec) { this.thoiGianLamViec = thoiGianLamViec; }
}