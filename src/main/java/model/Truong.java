package model;

import javax.persistence.*;

@Entity
@Table(name = "TRUONG")
public class Truong {

    @Id
    @Column(name = "MaTruong", length = 20)
    private String maTruong;

    @Column(name = "TenTruong", length = 100)
    private String tenTruong;

    // Constructor rỗng
    public Truong() {
    }

    // Constructor đầy đủ tham số
    public Truong(String maTruong, String tenTruong) {
        this.maTruong = maTruong;
        this.tenTruong = tenTruong;
    }

    // Trọn bộ Getter và Setter
    public String getMaTruong() { return maTruong; }
    public void setMaTruong(String maTruong) { this.maTruong = maTruong; }

    public String getTenTruong() { return tenTruong; }
    public void setTenTruong(String tenTruong) { this.tenTruong = tenTruong; }
}