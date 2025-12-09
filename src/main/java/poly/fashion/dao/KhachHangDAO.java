/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package poly.fashion.dao;

import java.util.List;
import poly.fashion.entity.KhachHang;

/**
 *
 * @author hp user
 */
public interface KhachHangDAO extends CrudDAO<KhachHang, String> {
   public List<KhachHang> selectAll();
   List<KhachHang> selectByPhone(String phone);

}
