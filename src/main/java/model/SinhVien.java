package model;

import javax.persistence.*;

@Entity
@Table(name = "SINHVIEN")
public class SinhVien {

    @Id
    @Column(name = "SoCMND", length = 15)
    private String soCMND;

    @Column(name = "HoTen", length = 50)
    private String hoTen;

    @Column(name = "Email", length = 50)
    private String email;

    @Column(name = "SoDT", length = 15)
    private String soDT;

    @Column(name = "DiaChi", length = 200)
    private String diaChi;

    // Constructor rỗng
    public SinhVien() {
    }

    // Constructor đầy đủ tham số
    public SinhVien(String soCMND, String hoTen, String email, String soDT, String diaChi) {
        this.soCMND = soCMND;
        this.hoTen = hoTen;
        this.email = email;
        this.soDT = soDT;
        this.diaChi = diaChi;
    }

    // Trọn bộ Getter và Setter
    public String getSoCMND() { return soCMND; }
    public void setSoCMND(String soCMND) { this.soCMND = soCMND; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSoDT() { return soDT; }
    public void setSoDT(String soDT) { this.soDT = soDT; }

    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }
}