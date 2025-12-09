/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.fashion.entity;
public class KhachHang {
    private String maKH;
    private String hoTen;
    private String dienThoai;
    private String gioiTinh;

    // Constructors
    public KhachHang() {}
    public KhachHang(String maKH, String hoTen, String dienThoai, String gioiTinh) {
        this.maKH = maKH;
        this.hoTen = hoTen;
        this.dienThoai = dienThoai;
        this.gioiTinh = gioiTinh;
    }

    // Getters and Setters
    public String getMaKH() { return maKH; }
    public void setMaKH(String maKH) { this.maKH = maKH; }
    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public String getDienThoai() { return dienThoai; }
    public void setDienThoai(String dienThoai) { this.dienThoai = dienThoai; }
    public String getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }
@Override
public String toString() {
    return this.getMaKH(); // hoặc tên field bạn dùng để hiển thị
}

}

