package poly.fashion.dao.impl;

import java.util.List;
import poly.fashion.dao.UsersDAO;
import poly.fashion.entity.Users;
import poly.fashion.util.XJdbc;
import poly.fashion.util.XQuery;

public class UsersDAOImpl implements UsersDAO {

    private final String insertSql = "INSERT INTO Users (Username, Password, Enabled, Fullname, Photo, Manager) VALUES (?, ?, ?, ?, ?, ?)";
    private final String updateSql = "UPDATE Users SET Password=?, Enabled=?, Fullname=?, Photo=?, Manager=? WHERE Username=?";
    private final String deleteSql = "DELETE FROM Users WHERE Username=?";
    private final String selectAllSql = "SELECT * FROM Users";
    private final String selectByIdSql = selectAllSql + " WHERE Username=?";

    @Override
    public Users create(Users entity) {
        XJdbc.executeUpdate(insertSql,
            entity.getUsername(),
            entity.getPassword(),
            entity.isEnabled(),
            entity.getFullname(),
            entity.getPhoto(),
            entity.isManager()
        );
        return entity;
    }

    @Override
    public void update(Users entity) {
        XJdbc.executeUpdate(updateSql,
            entity.getPassword(),
            entity.isEnabled(),
            entity.getFullname(),
            entity.getPhoto(),
            entity.isManager(),
            entity.getUsername()
        );
    }

    @Override
    public void deleteById(String username) {
        XJdbc.executeUpdate(deleteSql, username);
    }

    @Override
    public List<Users> findAll() {
        return XQuery.getBeanList(Users.class, selectAllSql);
    }

    @Override
    public Users findById(String username) {
        return XQuery.getSingleBean(Users.class, selectByIdSql, username);
    }
}
