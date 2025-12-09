package poly.fashion.dao.impl;

import java.util.List;
import poly.fashion.dao.SanPhamDAO;
import poly.fashion.entity.SanPham;
import poly.fashion.util.XJdbc;
import poly.fashion.util.XQuery;

public class SanPhamDAOImpl implements SanPhamDAO {

    private final String insertSql = "INSERT INTO SanPham (Id, Name, UnitPrice, Discount, CategoryId) VALUES (?, ?, ?, ?, ?)";
    private final String updateSql = "UPDATE SanPham SET Name=?, UnitPrice=?, Discount=?, CategoryId=? WHERE Id=?";
    private final String deleteSql = "DELETE FROM SanPham WHERE Id=?";
    private final String selectAllSql = "SELECT * FROM SanPham";
    private final String selectByIdSql = "SELECT * FROM SanPham WHERE Id=?";
    private final String selectByCategorySql = "SELECT * FROM SanPham WHERE CategoryId=?";

    @Override
    public SanPham create(SanPham entity) {
        XJdbc.executeUpdate(insertSql,
            entity.getId(),
            entity.getName(),
            entity.getUnitPrice(),
            entity.getDiscount(),
            entity.getCategoryId()
        );
        return entity;
    }

    @Override
    public void update(SanPham entity) {
        XJdbc.executeUpdate(updateSql,
            entity.getName(),
            entity.getUnitPrice(),
            entity.getDiscount(),
            entity.getCategoryId(),
            entity.getId()
        );
    }

    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteSql, id);
    }

    @Override
    public List<SanPham> findAll() {
        return XQuery.getBeanList(SanPham.class, selectAllSql);
    }

    @Override
    public SanPham findById(String id) {
        return XQuery.getSingleBean(SanPham.class, selectByIdSql, id);
    }

    @Override
    public List<SanPham> findByCategoryId(String categoryId) {
        return XQuery.getBeanList(SanPham.class, selectByCategorySql, categoryId);
    }
}
