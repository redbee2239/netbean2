package poly.model;

import org.junit.Test;
import static org.junit.Assert.*;
import poly.fashion.entity.SanPham;

public class ProductTest {

    @Test
    public void testTotalValue() {
        SanPham sp = new SanPham("SP01", "Áo thun", 100000, 10, "CAT01");
        double expected = 90000; 
        assertEquals(expected, sp.getTotalValue(), 0.001);
    }

    @Test
    public void testApplyDiscount() {
        SanPham sp = new SanPham("SP01", "Áo thun", 100000, 20, "CAT01");
        sp.applyDiscount(10);
        assertEquals(90, sp.getDiscount(), 0.01); // discount từ 20% còn 10%
    }

    @Test
    public void testGetName() {
        SanPham sp = new SanPham("SP01", "Quần jean", 200000, 5, "CAT01");
        assertEquals("Quần jean", sp.getName());
    }
}
