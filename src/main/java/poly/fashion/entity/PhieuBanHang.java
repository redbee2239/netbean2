package poly.fashion.entity;

import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entity PhieuBanHang — dùng maKH liên kết tới KhachHang (không dùng CardId nữa)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PhieuBanHang {
    private Long id;          // Id (BIGINT)
    private String username;  // Tên nhân viên (foreign key -> Users.Username)
    private String maKH;      // Mã khách hàng (MaKH) liên kết tới KhachHang.MaKH
    @Builder.Default
    private Date checkin = new Date();   // thời điểm tạo / đặt hàng
    private Date checkout;    // thời điểm thanh toán
    private Integer status;   // 0 = Servicing, 1 = Completed, 2 = Canceled

    public enum Status {
        Servicing, Completed, Canceled;
    }

    public static final String DATE_PATTERN = "HH:mm:ss dd-MM-yyyy";
}
