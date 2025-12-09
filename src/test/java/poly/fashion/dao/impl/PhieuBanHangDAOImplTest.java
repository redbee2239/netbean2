/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package poly.fashion.dao.impl;

import java.util.Date;
import java.util.List;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import poly.fashion.entity.PhieuBanHang;

/**
 *
 * @author Administrator
 */
public class PhieuBanHangDAOImplTest {
    
    public PhieuBanHangDAOImplTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of create method, of class PhieuBanHangDAOImpl.
     */
    @Test
    public void testCreate() {
        System.out.println("create");
        PhieuBanHang entity = null;
        PhieuBanHangDAOImpl instance = new PhieuBanHangDAOImpl();
        PhieuBanHang expResult = null;
        PhieuBanHang result = instance.create(entity);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of update method, of class PhieuBanHangDAOImpl.
     */
    @Test
    public void testUpdate() {
        System.out.println("update");
        PhieuBanHang entity = null;
        PhieuBanHangDAOImpl instance = new PhieuBanHangDAOImpl();
        instance.update(entity);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of deleteById method, of class PhieuBanHangDAOImpl.
     */
    @Test
    public void testDeleteById() {
        System.out.println("deleteById");
        Long id = null;
        PhieuBanHangDAOImpl instance = new PhieuBanHangDAOImpl();
        instance.deleteById(id);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of findAll method, of class PhieuBanHangDAOImpl.
     */
    @Test
    public void testFindAll() {
        System.out.println("findAll");
        PhieuBanHangDAOImpl instance = new PhieuBanHangDAOImpl();
        List<PhieuBanHang> expResult = null;
        List<PhieuBanHang> result = instance.findAll();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of findById method, of class PhieuBanHangDAOImpl.
     */
    @Test
    public void testFindById() {
        System.out.println("findById");
        Long id = null;
        PhieuBanHangDAOImpl instance = new PhieuBanHangDAOImpl();
        PhieuBanHang expResult = null;
        PhieuBanHang result = instance.findById(id);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of findByUsername method, of class PhieuBanHangDAOImpl.
     */
    @Test
    public void testFindByUsername() {
        System.out.println("findByUsername");
        String username = "";
        PhieuBanHangDAOImpl instance = new PhieuBanHangDAOImpl();
        List<PhieuBanHang> expResult = null;
        List<PhieuBanHang> result = instance.findByUsername(username);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of findByMaKH method, of class PhieuBanHangDAOImpl.
     */
    @Test
    public void testFindByMaKH() {
        System.out.println("findByMaKH");
        String maKH = "";
        PhieuBanHangDAOImpl instance = new PhieuBanHangDAOImpl();
        List<PhieuBanHang> expResult = null;
        List<PhieuBanHang> result = instance.findByMaKH(maKH);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of findServicingByMaKH method, of class PhieuBanHangDAOImpl.
     */
    @Test
    public void testFindServicingByMaKH() {
        System.out.println("findServicingByMaKH");
        String maKH = "";
        PhieuBanHangDAOImpl instance = new PhieuBanHangDAOImpl();
        PhieuBanHang expResult = null;
        PhieuBanHang result = instance.findServicingByMaKH(maKH);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of findByTimeRange method, of class PhieuBanHangDAOImpl.
     */
    @Test
    public void testFindByTimeRange() {
        System.out.println("findByTimeRange");
        Date from = null;
        Date to = null;
        PhieuBanHangDAOImpl instance = new PhieuBanHangDAOImpl();
        List<PhieuBanHang> expResult = null;
        List<PhieuBanHang> result = instance.findByTimeRange(from, to);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of findByUserAndTimeRange method, of class PhieuBanHangDAOImpl.
     */
    @Test
    public void testFindByUserAndTimeRange() {
        System.out.println("findByUserAndTimeRange");
        String username = "";
        Date from = null;
        Date to = null;
        PhieuBanHangDAOImpl instance = new PhieuBanHangDAOImpl();
        List<PhieuBanHang> expResult = null;
        List<PhieuBanHang> result = instance.findByUserAndTimeRange(username, from, to);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
