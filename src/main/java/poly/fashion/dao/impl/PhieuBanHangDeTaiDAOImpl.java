package poly.fashion.dao.impl;

import java.util.List;
import poly.fashion.entity.PhieuBanHangDeTai;
import poly.fashion.util.XJdbc;
import poly.fashion.dao.PhieuBanHangDeTaiDAO;
import poly.fashion.util.XQuery;

public class PhieuBanHangDeTaiDAOImpl implements PhieuBanHangDeTaiDAO {

    private final String createSql = "INSERT INTO PhieuBanHangDeTai (PhieuBanHangId, SanPhamId, UnitPrice, Discount, Quantity)VALUES (?, ?, ?, ?, ?)";
    private final String updateSql = "UPDATE PhieuBanHangDeTai SET PhieuBanHangId=?, SanPhamId=?, UnitPrice=?, Discount=?, Quantity=? WHERE Id=?";
    private final String deleteByIdSql = "DELETE FROM PhieuBanHangDeTai WHERE Id=?";
    private final String findAllSql = "SELECT d.*, sp.Name AS drinkName FROM PhieuBanHangDeTai d JOIN SanPham sp ON sp.Id = d.SanPhamId";
    private final String findByIdSql = findAllSql + " WHERE d.Id = ?";
    private final String findLastSql = findAllSql + " WHERE d.Id = (SELECT MAX(Id) FROM PhieuBanHangDeTai)";
    private final String findByBillIdSql = findAllSql + " WHERE d.PhieuBanHangId = ?";
    private final String findByDrinkIdSql = findAllSql + " WHERE d.SanPhamId = ?";

@Override
public PhieuBanHangDeTai create(PhieuBanHangDeTai entity) {
    Object[] values = {
        entity.getPhieuBanHangId(),
        entity.getSanPhamId(),
        entity.getUnitPrice(),
        entity.getDiscount(),
        entity.getQuantity()
    };
    XJdbc.executeUpdate(createSql, values);
    return XQuery.getSingleBean(PhieuBanHangDeTai.class, findLastSql);
}

@Override
public void update(PhieuBanHangDeTai entity) {
    Object[] values = {
        entity.getPhieuBanHangId(),
        entity.getSanPhamId(),
        entity.getUnitPrice(),
        entity.getDiscount(),
        entity.getQuantity(),
        entity.getId()
    };
    XJdbc.executeUpdate(updateSql, values);
}

@Override
public void deleteById(Long id) {
    XJdbc.executeUpdate(deleteByIdSql, id);
}

@Override
public List<PhieuBanHangDeTai> findAll() {
    return XQuery.getBeanList(PhieuBanHangDeTai.class, findAllSql);
}

@Override
public PhieuBanHangDeTai findById(Long id) {
    return XQuery.getSingleBean(PhieuBanHangDeTai.class, findByIdSql, id);
}
@Override
public List<PhieuBanHangDeTai> findByBillId(Long billId) {
    return XQuery.getBeanList(PhieuBanHangDeTai.class, findByBillIdSql, billId);
}

    @Override
    public List<PhieuBanHangDeTai> findByDrinkId(String drinkId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
