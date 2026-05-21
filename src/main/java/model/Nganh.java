package model;

import javax.persistence.*;

@Entity
@Table(name = "NGHANH")
public class Nganh {

    @Id
    @Column(name = "MaNganh", length = 20)
    private String maNganh;

    @Column(name = "TenNganh", length = 100)
    private String tenNganh;

    // Constructor rỗng
    public Nganh() {
    }

    // Constructor đầy đủ tham số
    public Nganh(String maNganh, String tenNganh) {
        this.maNganh = maNganh;
        this.tenNganh = tenNganh;
    }

    // Trọn bộ Getter và Setter
    public String getMaNganh() { return maNganh; }
    public void setMaNganh(String maNganh) { this.maNganh = maNganh; }

    public String getTenNganh() { return tenNganh; }
    public void setTenNganh(String tenNganh) { this.tenNganh = tenNganh; }
}