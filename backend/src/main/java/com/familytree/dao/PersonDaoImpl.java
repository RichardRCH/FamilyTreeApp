package com.familytree.dao;

import com.familytree.model.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Date;
import java.util.List;

@Repository
public class PersonDaoImpl implements PersonDao {

    private JdbcTemplate jdbc;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        this.jdbc = new JdbcTemplate(dataSource);
    }

    private static final RowMapper<Person> ROW_MAPPER = (rs, rowNum) -> {
        Person p = new Person();
        p.setId(rs.getLong("id"));
        p.setFirstName(rs.getString("first_name"));
        p.setLastName(rs.getString("last_name"));
        p.setCategoryId(rs.getLong("category_id"));
        p.setDateOfBirth(rs.getDate("date_of_birth"));
        p.setDateOfDeath(rs.getDate("date_of_death"));
        p.setCountry(rs.getString("country"));
        p.setCity(rs.getString("city"));
        long fatherId = rs.getLong("father_id");
        p.setFatherId(rs.wasNull() ? null : fatherId);
        long motherId = rs.getLong("mother_id");
        p.setMotherId(rs.wasNull() ? null : motherId);
        return p;
    };

    private static final String COLS =
        "id, first_name, last_name, category_id, date_of_birth, date_of_death, country, city, father_id, mother_id";

    private static final String SELECT_ALL_COLS =
        "SELECT " + COLS + " FROM ft_person";

    @Override
    public Long insert(Person p) {
        return jdbc.queryForObject(
            "INSERT INTO ft_person (first_name, last_name, category_id, date_of_birth, date_of_death, country, city, father_id, mother_id) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING id",
            Long.class,
            p.getFirstName(), p.getLastName(), p.getCategoryId(),
            p.getDateOfBirth() != null ? new Date(p.getDateOfBirth().getTime()) : null,
            p.getDateOfDeath() != null ? new Date(p.getDateOfDeath().getTime()) : null,
            p.getCountry(), p.getCity(), p.getFatherId(), p.getMotherId()
        );
    }

    @Override
    public void update(Person p) {
        jdbc.update(
            "UPDATE ft_person SET first_name=?, last_name=?, category_id=?, date_of_birth=?, date_of_death=?, country=?, city=?, father_id=?, mother_id=? WHERE id=?",
            p.getFirstName(), p.getLastName(), p.getCategoryId(),
            p.getDateOfBirth() != null ? new Date(p.getDateOfBirth().getTime()) : null,
            p.getDateOfDeath() != null ? new Date(p.getDateOfDeath().getTime()) : null,
            p.getCountry(), p.getCity(), p.getFatherId(), p.getMotherId(), p.getId()
        );
    }

    @Override
    public void delete(Long id) {
        jdbc.update("DELETE FROM ft_person WHERE id = ?", id);
    }

    @Override
    public Person findById(Long id) {
        List<Person> results = jdbc.query(
            SELECT_ALL_COLS + " WHERE id = ?",
            ROW_MAPPER, id
        );
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public List<Person> findAll() {
        return jdbc.query(SELECT_ALL_COLS + " ORDER BY last_name, first_name", ROW_MAPPER);
    }

    @Override
    public List<Person> findChildren(Long parentId) {
        return jdbc.query(
            SELECT_ALL_COLS + " WHERE father_id = ? OR mother_id = ?",
            ROW_MAPPER, parentId, parentId
        );
    }

    @Override
    public List<Person> findAncestors(Long personId) {
        String sql =
            "WITH RECURSIVE ancestors AS (" +
            "  SELECT " + COLS + ", 1 AS depth" +
            "  FROM ft_person WHERE id IN (" +
            "    SELECT father_id FROM ft_person WHERE id = ? AND father_id IS NOT NULL" +
            "    UNION ALL" +
            "    SELECT mother_id FROM ft_person WHERE id = ? AND mother_id IS NOT NULL" +
            "  )" +
            "  UNION ALL" +
            "  SELECT p.id, p.first_name, p.last_name, p.category_id, p.date_of_birth, p.date_of_death, p.country, p.city, p.father_id, p.mother_id, a.depth + 1" +
            "  FROM ft_person p JOIN ancestors a ON p.id = a.father_id OR p.id = a.mother_id" +
            ")" +
            "SELECT " + COLS + " FROM ancestors ORDER BY depth";
        return jdbc.query(sql, ROW_MAPPER, personId, personId);
    }
}
