/*
 * Click nfs://.netbeans/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nfs://.netbeans/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.fashion.dao.impl;

import java.util.List;
import poly.fashion.dao.CrudDAO;
import poly.fashion.entity.KhachHang;
import poly.fashion.util.XJdbc;
import poly.fashion.util.XQuery;
import poly.fashion.dao.KhachHangDAO;

/**
 *
 * @author hp user
 */
public class KhachHangDAOImpl implements KhachHangDAO {

    private final String createSql = "INSERT INTO KhachHang (MaKH, HoTen, DienThoai, GioiTinh) VALUES (?, ?, ?, ?)";
    private final String updateSql = "UPDATE KhachHang SET HoTen = ?, DienThoai = ?, GioiTinh = ? WHERE MaKH = ?";
    private final String deleteByIdSql = "DELETE FROM KhachHang WHERE MaKH = ?";
    private final String findAllSql = "SELECT * FROM KhachHang";
    private final String findByIdSql = findAllSql + " WHERE MaKH = ?";

    @Override
    public KhachHang create(KhachHang entity) {
        try {
            Object[] values = {
                entity.getMaKH(),
                entity.getHoTen(),
                entity.getDienThoai(),
                entity.getGioiTinh()
            };
            XJdbc.executeUpdate(createSql, values);
            return entity;
        } catch (Exception e) {
            e.printStackTrace();
            return null; // Trả về null nếu có lỗi
        }
    }

    @Override
    public void update(KhachHang entity) {
        try {
            Object[] values = {
                entity.getHoTen(),
                entity.getDienThoai(),
                entity.getGioiTinh(),
                entity.getMaKH()
            };
            XJdbc.executeUpdate(updateSql, values);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteById(String MaKH) {
        try {
            XJdbc.executeUpdate(deleteByIdSql, MaKH);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<KhachHang> findAll() {
        try {
            return XQuery.getBeanList(KhachHang.class, findAllSql);
        } catch (Exception e) {
            e.printStackTrace();
            return List.of(); // Trả về danh sách rỗng nếu có lỗi
        }
    }

    @Override
    public KhachHang findById(String MaKH) {
        try {
            return XQuery.getSingleBean(KhachHang.class, findByIdSql, MaKH);
        } catch (Exception e) {
            e.printStackTrace();
            return null; // Trả về null nếu không tìm thấy
        }
    }

    @Override
    public List<KhachHang> selectAll() {
        return findAll(); // Hợp nhất với findAll để tránh trùng lặp
    }

    @Override
    public List<KhachHang> selectByPhone(String phone) {
        String sql = "SELECT * FROM KhachHang WHERE DienThoai LIKE ?";
        return XQuery.getBeanList(KhachHang.class, sql, "%" + phone + "%");
    }

}
