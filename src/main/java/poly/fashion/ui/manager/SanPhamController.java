/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package poly.fashion.ui.manager;


import poly.fashion.entity.SanPham;

/**
 *
 * @author Admin
 */
public interface SanPhamController extends CrudController<SanPham>{
    void fillCategories();
    void chooseFile();
}
