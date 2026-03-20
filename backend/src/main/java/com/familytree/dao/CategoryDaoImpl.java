package com.familytree.dao;

import com.familytree.model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.List;

@Repository
public class CategoryDaoImpl implements CategoryDao {

    private JdbcTemplate jdbc;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        this.jdbc = new JdbcTemplate(dataSource);
    }

    private static final RowMapper<Category> ROW_MAPPER = (rs, rowNum) -> {
        Category c = new Category();
        c.setId(rs.getLong("id"));
        c.setName(rs.getString("name"));
        c.setDescription(rs.getString("description"));
        return c;
    };

    @Override
    public Long insert(Category category) {
        return jdbc.queryForObject(
            "INSERT INTO ft_category (name, description) VALUES (?, ?) RETURNING id",
            Long.class,
            category.getName(), category.getDescription()
        );
    }

    @Override
    public void update(Category category) {
        jdbc.update(
            "UPDATE ft_category SET name = ?, description = ? WHERE id = ?",
            category.getName(), category.getDescription(), category.getId()
        );
    }

    @Override
    public void delete(Long id) {
        jdbc.update("DELETE FROM ft_category WHERE id = ?", id);
    }

    @Override
    public Category findById(Long id) {
        List<Category> results = jdbc.query(
            "SELECT id, name, description FROM ft_category WHERE id = ?",
            ROW_MAPPER, id
        );
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public List<Category> findAll() {
        return jdbc.query(
            "SELECT id, name, description FROM ft_category ORDER BY name",
            ROW_MAPPER
        );
    }
}
