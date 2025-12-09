/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package poly.fashion.dao;
import java.util.List;
import poly.fashion.entity.ThanhToan;

public interface ThanhToanDAO {
    ThanhToan create(ThanhToan entity);
    void update(ThanhToan entity);
    void deleteById(String id);
    List<ThanhToan> findAll();
    ThanhToan findById(String id);
}