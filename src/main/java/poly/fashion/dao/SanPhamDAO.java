package poly.fashion.dao;

import java.util.List;
import poly.fashion.entity.SanPham;

public interface SanPhamDAO {

    SanPham create(SanPham entity);

    void update(SanPham entity);

    void deleteById(String id);

    List<SanPham> findAll();

    SanPham findById(String id);

    List<SanPham> findByCategoryId(String categoryId);
}