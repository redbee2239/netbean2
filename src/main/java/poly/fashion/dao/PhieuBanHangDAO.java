package poly.fashion.dao;

import java.util.Date;
import java.util.List;
import poly.fashion.entity.PhieuBanHang;

/**
 * DAO interface cho PhieuBanHang
 */
public interface PhieuBanHangDAO extends CrudDAO<PhieuBanHang, Long> {
    PhieuBanHang create(PhieuBanHang entity);
    void update(PhieuBanHang entity);
    void deleteById(Long id);
    List<PhieuBanHang> findAll();
    PhieuBanHang findById(Long id);
    List<PhieuBanHang> findByUsername(String username);
    List<PhieuBanHang> findByMaKH(String maKH);
    PhieuBanHang findServicingByMaKH(String maKH);
    public List<PhieuBanHang> findByUserAndTimeRange(String username, Date from, Date to);
    public List<PhieuBanHang> findByTimeRange(Date from, Date to);
}
