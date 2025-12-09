package poly.fashion.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SanPham {
    private String id;          // MaSP
    private String name;        // TenSP
    private double unitPrice;   // DonGia
    private double discount;    // GiamGia
    private String categoryId;  // CategoryId (FK)

    // ⭐ Tính giá sau khi giảm
    public double getTotalValue() {
        return unitPrice - (unitPrice * discount / 100.0);
    }

    // ⭐ Áp dụng giảm giá mới
    public void applyDiscount(int newDiscount) {
        this.discount = newDiscount;
    }
}
