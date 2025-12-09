/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package poly.fashion.ui;

import poly.fashion.entity.PhieuBanHang;

/**
 *
 * @author Admin
 */
public interface SanPhamController {
    void setBill(PhieuBanHang phieubanhang);
    void open();
    void fillCategories();
    void fillDrinks();
    void addDrinkToBill();
}
