package poly.fashion.entity;

import java.util.Date;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LichSu {
    private int maLichSu;
    private int maKhachHang;
    private Date ngayDat;
    private String trangThai;
}

