package poly.fashion.dao;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import poly.fashion.dao.impl.UsersDAOImpl;
import poly.fashion.entity.Users;

public class UsersDAOTest {

    private UsersDAOImpl dao;
    private Users validUser;

    @Before
    public void setUp() {
        dao = mock(UsersDAOImpl.class);

        // User hợp lệ
        validUser = new Users();
        validUser.setUsername("admin");
        validUser.setPassword("123");

        // Mặc định trả user nếu username = "admin"
        when(dao.findById("admin")).thenReturn(validUser);
        when(dao.findById("wrong")).thenReturn(null);
    }

    // Hàm login giống thực tế
    private boolean login(String username, String password) {
        if (username == null || username.trim().isEmpty()) return false;
        if (password == null || password.trim().isEmpty()) return false;

        Users u = dao.findById(username);
        return u != null && password.equals(u.getPassword());
    }

    @Test
    public void testEmptyUsername() {
        assertFalse("Username trống phải trả false",
                login("", "123"));
    }

    @Test
    public void testEmptyPassword() {
        assertFalse("Password trống phải trả false",
                login("admin", ""));
    }

    @Test
    public void testWrongUsername() {
        assertFalse("Sai username phải trả false",
                login("wrong", "123"));
    }

    @Test
    public void testWrongPassword() {
        assertFalse("Sai password phải trả false",
                login("admin", "999"));
    }

    @Test
    public void testEmptyUsernameAndPassword() {
        assertFalse("Cả username và password trống phải false",
                login("", ""));
    }

    @Test
    public void testCorrectUsernamePassword() {
        assertTrue("Đúng username và password phải true",
                login("admin", "123"));
    }
}
