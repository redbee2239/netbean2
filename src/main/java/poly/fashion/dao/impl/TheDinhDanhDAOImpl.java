package poly.fashion.dao.impl;

import java.util.List;
import poly.fashion.dao.TheDinhDanhDAO;
import poly.fashion.entity.TheDinhDanh;
import poly.fashion.util.XJdbc;
import poly.fashion.util.XQuery;

public class TheDinhDanhDAOImpl implements TheDinhDanhDAO {

    private final String INSERT_SQL = "INSERT INTO TheDinhDanh (Id, Status) VALUES (?, ?)";
    private final String UPDATE_SQL = "UPDATE TheDinhDanh SET Status = ? WHERE Id = ?";
    private final String DELETE_SQL = "DELETE FROM TheDinhDanh WHERE Id = ?";
    
    private final String SELECT_ALL_SQL = "SELECT * FROM TheDinhDanh";
    private final String SELECT_BY_ID_SQL = SELECT_ALL_SQL + " WHERE Id = ?";

    @Override
    public TheDinhDanh create(TheDinhDanh entity) {
        Object[] args = {
            entity.getId(),
            entity.getStatus()
        };
        XJdbc.executeUpdate(INSERT_SQL, args);
        return entity;
    }

    @Override
    public void update(TheDinhDanh entity) {
        Object[] args = {
            entity.getStatus(),
            entity.getId()
        };
        XJdbc.executeUpdate(UPDATE_SQL, args);
    }

    @Override
    public void deleteById(Integer id) {
        XJdbc.executeUpdate(DELETE_SQL, id);
    }

    @Override
    public List<TheDinhDanh> findAll() {
        return XQuery.getBeanList(TheDinhDanh.class, SELECT_ALL_SQL);
    }

    @Override
    public TheDinhDanh findById(Integer id) {
        return XQuery.getSingleBean(TheDinhDanh.class, SELECT_BY_ID_SQL, id);
    }
}
