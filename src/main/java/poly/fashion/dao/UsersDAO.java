package poly.fashion.dao;

import java.util.List;
import poly.fashion.entity.Users;

public interface UsersDAO {
    Users create(Users entity);
    void update(Users entity);
    void deleteById(String username);
    List<Users> findAll();
    Users findById(String username);
}