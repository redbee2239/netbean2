package poly.fashion.dao;

import java.util.Date;
import java.util.List;
import poly.fashion.entity.DoanhThu;

public interface DoanhThuDAO{
    List<DoanhThu.ByCategory> getByCategory(Date begin, Date end);
    List<DoanhThu.ByUser> getByUser(Date begin, Date end);
}
