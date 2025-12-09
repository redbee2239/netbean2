/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.fashion.dao.impl;

import poly.fashion.util.XJdbc;
import poly.fashion.util.XQuery;
import java.util.List;
import poly.fashion.dao.ThanhToanDAO;
import poly.fashion.entity.ThanhToan;

public class ThanhToanDAOImpl implements ThanhToanDAO {

    private final String insertSql = "INSERT INTO ThanhToan (MaThanhToan, NgayLap, Gia, HinhThuc) VALUES (?, ?, ?, ?)";
    private final String updateSql = "UPDATE ThanhToan SET NgayLap = ?, Gia = ?, HinhThuc = ? WHERE MaThanhToan = ?";
    private final String deleteSql = "DELETE FROM ThanhToan WHERE MaThanhToan = ?";
    private final String selectAllSql = "SELECT * FROM ThanhToan";
    private final String selectByIdSql = "SELECT * FROM ThanhToan WHERE MaThanhToan = ?";

    @Override
    public ThanhToan create(ThanhToan entity) {
        XJdbc.executeUpdate(insertSql,
            entity.getMaThanhToan(),
            new java.sql.Date(entity.getNgayLap().getTime()),
            entity.getGia(),
            entity.getHinhThuc()
        );
        return entity;
    }

    @Override
    public void update(ThanhToan entity) {
        XJdbc.executeUpdate(updateSql,
            new java.sql.Date(entity.getNgayLap().getTime()),
            entity.getGia(),
            entity.getHinhThuc(),
            entity.getMaThanhToan()
        );
    }

    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteSql, id);
    }

    @Override
    public List<ThanhToan> findAll() {
        return XQuery.getBeanList(ThanhToan.class, selectAllSql);
    }

    @Override
    public ThanhToan findById(String id) {
        return XQuery.getSingleBean(ThanhToan.class, selectByIdSql, id);
    }
}