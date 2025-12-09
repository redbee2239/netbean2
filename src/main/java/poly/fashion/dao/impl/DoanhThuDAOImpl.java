package poly.fashion.dao.impl;

import java.util.Date;
import java.util.List;
import poly.fashion.dao.DoanhThuDAO;
import poly.fashion.entity.DoanhThu;
import poly.fashion.entity.DoanhThu.ByCategory;
import poly.fashion.entity.DoanhThu.ByUser;
import poly.fashion.util.XQuery;

public class DoanhThuDAOImpl implements DoanhThuDAO {

@Override
public List<DoanhThu.ByCategory> getByCategory(Date begin, Date end) {
    String byCategorySql =
    "SELECT lsp.Name AS Category, "
    + " sum(detail.UnitPrice * detail.Quantity * (1 - detail.Discount)) AS Revenue, "
    + " sum(detail.Quantity) AS Quantity, "
    + " min(detail.UnitPrice) AS MinPrice, "
    + " max(detail.UnitPrice) AS MaxPrice, "
    + " avg(detail.UnitPrice) AS AvgPrice "
    + "FROM PhieuBanHangDeTai detail "
    + " JOIN SanPham sp ON sp.Id = detail.SanPhamId "
    + " JOIN LoaiSanPham lsp ON lsp.Id = sp.CategoryId "
    + " JOIN PhieuBanHang bill ON bill.Id = detail.PhieuBanHangId "
    + "WHERE bill.Status = 1 "
    + " AND bill.Checkout IS NOT NULL "
    + " AND bill.Checkout BETWEEN ? AND ? "
    + "GROUP BY lsp.Name "
    + "ORDER BY Revenue DESC";

    return XQuery.getBeanList(DoanhThu.ByCategory.class, byCategorySql, begin, end);
}


@Override
public List<DoanhThu.ByUser> getByUser(Date begin, Date end) {
String byUserSql =
 "SELECT bill.Username AS Username, "
            + "       SUM(detail.UnitPrice * detail.Quantity * (1 - detail.Discount)) AS Revenue, "
            + "       COUNT(DISTINCT detail.PhieuBanHangId) AS Quantity, "
            + "       MIN(bill.Checkin) AS FirstTime, "
            + "       MAX(bill.Checkin) AS LastTime "
            + "FROM PhieuBanHangDeTai detail "
            + "JOIN PhieuBanHang bill ON bill.Id = detail.PhieuBanHangId "
            + "WHERE bill.Status = 1 "
            + "  AND bill.Checkout IS NOT NULL "
            + "  AND bill.Checkout BETWEEN ? AND ? "
            + "GROUP BY bill.Username "
            + "ORDER BY Revenue DESC";

    return XQuery.getBeanList(DoanhThu.ByUser.class, byUserSql, begin, end);
}
}
