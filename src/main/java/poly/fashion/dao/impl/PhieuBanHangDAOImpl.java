package poly.fashion.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import poly.fashion.dao.PhieuBanHangDAO;
import poly.fashion.entity.PhieuBanHang;
import poly.fashion.util.XAuth;
import poly.fashion.util.XJdbc;
import poly.fashion.util.XQuery;


public class PhieuBanHangDAOImpl implements PhieuBanHangDAO {

    private final String createSql = "INSERT INTO PhieuBanHang (Username, MaKH, Checkin, Status) VALUES (?, ?, ?, ?)";
    private final String updateSql = "UPDATE PhieuBanHang SET Username=?, MaKH=?, Checkin=?, Checkout=?, Status=? WHERE Id=?";
    private final String deleteByIdSql = "DELETE FROM PhieuBanHang WHERE Id=?";

    private final String findAllSql = "SELECT * FROM PhieuBanHang";
    private final String findByIdSql = findAllSql + " WHERE Id=?";
    private final String findLastSql = findAllSql + " WHERE Id = (SELECT MAX(Id) FROM PhieuBanHang)";
    private final String findByUsernameSql = findAllSql + " WHERE Username=?";
    private final String findByMaKHSql = findAllSql + " WHERE MaKH=?";
    private final String findServicingByMaKHSql = findAllSql + " WHERE MaKH=? AND Status=0";
    private final String findByUsernameAndTimeRangeSql = findAllSql + " WHERE Username=? AND Checkin BETWEEN ? AND ? ORDER BY Checkin DESC";
    private final String findByTimeRangeSql = findAllSql + " WHERE Checkin BETWEEN ? AND ? ORDER BY Checkin DESC";

    @Override
    public PhieuBanHang create(PhieuBanHang entity) {
        Object[] args = {
            entity.getUsername(),
            entity.getMaKH(),
            entity.getCheckin(),
            entity.getStatus()
        };
        XJdbc.executeUpdate(createSql, args);
        return XQuery.getSingleBean(PhieuBanHang.class, findLastSql);
    }

    @Override
    public void update(PhieuBanHang entity) {
        Object[] args = {
            entity.getUsername(),
            entity.getMaKH(),
            entity.getCheckin(),
            entity.getCheckout(),
            entity.getStatus(),
            entity.getId()
        };
        XJdbc.executeUpdate(updateSql, args);
    }

    @Override
    public void deleteById(Long id) {
        XJdbc.executeUpdate(deleteByIdSql, id);
    }

    @Override
    public List<PhieuBanHang> findAll() {
        return XQuery.getBeanList(PhieuBanHang.class, findAllSql);
    }

    @Override
    public PhieuBanHang findById(Long id) {
        return XQuery.getSingleBean(PhieuBanHang.class, findByIdSql, id);
    }

    @Override
    public List<PhieuBanHang> findByUsername(String username) {
        return XQuery.getBeanList(PhieuBanHang.class, findByUsernameSql, username);
    }

    @Override
    public List<PhieuBanHang> findByMaKH(String maKH) {
        return XQuery.getBeanList(PhieuBanHang.class, findByMaKHSql, maKH);
    }

    @Override
    public PhieuBanHang findServicingByMaKH(String maKH) {
        PhieuBanHang bill = XQuery.getSingleBean(PhieuBanHang.class, findServicingByMaKHSql, maKH);
        if (bill == null) {
            PhieuBanHang newBill = new PhieuBanHang();
            newBill.setMaKH(maKH);
            newBill.setCheckin(new Date());
            newBill.setStatus(0); // Servicing
            newBill.setUsername(XAuth.user.getUsername());
            bill = this.create(newBill);
        }
        return bill;
    }

@Override
public List<PhieuBanHang> findByTimeRange(Date from, Date to) {
    List<PhieuBanHang> list = new ArrayList<>();
    try (ResultSet rs = XJdbc.executeQuery(
            findByTimeRangeSql,
            new java.sql.Timestamp(from.getTime()),
            new java.sql.Timestamp(to.getTime())
    )) {
        while (rs.next()) {
            PhieuBanHang entity = new PhieuBanHang();
            entity.setId(rs.getLong("Id"));
            entity.setUsername(rs.getString("Username"));
            entity.setMaKH(rs.getString("MaKH"));
            entity.setCheckin(rs.getTimestamp("Checkin"));
            entity.setCheckout(rs.getTimestamp("Checkout"));
            entity.setStatus(rs.getInt("Status"));
            list.add(entity);
        }
    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
    return list;
}


@Override
public List<PhieuBanHang> findByUserAndTimeRange(String username, Date from, Date to) {
    List<PhieuBanHang> list = new ArrayList<>();
    try (ResultSet rs = XJdbc.executeQuery(
            findByUsernameAndTimeRangeSql,
            username,
            new java.sql.Timestamp(from.getTime()),
            new java.sql.Timestamp(to.getTime())
    )) {
        while (rs.next()) {
            PhieuBanHang entity = new PhieuBanHang();
            entity.setId(rs.getLong("Id"));
            entity.setUsername(rs.getString("Username"));
            entity.setMaKH(rs.getString("MaKH"));
            entity.setCheckin(rs.getTimestamp("Checkin"));
            entity.setCheckout(rs.getTimestamp("Checkout"));
            entity.setStatus(rs.getInt("Status"));
            list.add(entity);
        }
    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
    return list;
}

}
