-- ============================================================
-- packages/fn_person.sql
-- PostgreSQL functions – Person CRUD + tree queries (optional)
-- ============================================================

-- PostgreSQL functions – Person CRUD
-- Note: the Java DAO layer uses JdbcTemplate with plain SQL directly.
-- These functions are optional database-side equivalents.

CREATE OR REPLACE FUNCTION fn_insert_person(
    p_first_name    VARCHAR, p_last_name VARCHAR, p_category_id INTEGER,
    p_date_of_birth DATE,    p_date_of_death DATE,
    p_country VARCHAR,       p_city VARCHAR,
    p_father_id INTEGER,     p_mother_id INTEGER
) RETURNS INTEGER AS $$
DECLARE v_id INTEGER;
BEGIN
    INSERT INTO ft_person (first_name, last_name, category_id, date_of_birth, date_of_death, country, city, father_id, mother_id)
    VALUES (p_first_name, p_last_name, p_category_id, p_date_of_birth, p_date_of_death, p_country, p_city, p_father_id, p_mother_id)
    RETURNING id INTO v_id;
    RETURN v_id;
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_update_person(
    p_id INTEGER,
    p_first_name VARCHAR, p_last_name VARCHAR, p_category_id INTEGER,
    p_date_of_birth DATE, p_date_of_death DATE,
    p_country VARCHAR,    p_city VARCHAR,
    p_father_id INTEGER,  p_mother_id INTEGER
) RETURNS VOID AS $$
BEGIN
    UPDATE ft_person SET first_name=p_first_name, last_name=p_last_name, category_id=p_category_id,
        date_of_birth=p_date_of_birth, date_of_death=p_date_of_death,
        country=p_country, city=p_city, father_id=p_father_id, mother_id=p_mother_id
    WHERE id = p_id;
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_delete_person(p_id INTEGER) RETURNS VOID AS $$
BEGIN
    DELETE FROM ft_person WHERE id = p_id;
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_get_all_persons()
RETURNS SETOF ft_person AS $$
BEGIN
    RETURN QUERY SELECT * FROM ft_person ORDER BY last_name, first_name;
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_get_children(p_parent_id INTEGER)
RETURNS SETOF ft_person AS $$
BEGIN
    RETURN QUERY SELECT * FROM ft_person WHERE father_id = p_parent_id OR mother_id = p_parent_id;
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_get_ancestors(p_person_id INTEGER)
RETURNS SETOF ft_person AS $$
BEGIN
    RETURN QUERY
    WITH RECURSIVE ancestors AS (
        SELECT p.* FROM ft_person p
        WHERE p.id IN (
            SELECT father_id FROM ft_person WHERE id = p_person_id AND father_id IS NOT NULL
            UNION ALL
            SELECT mother_id FROM ft_person WHERE id = p_person_id AND mother_id IS NOT NULL
        )
        UNION ALL
        SELECT p.* FROM ft_person p
        JOIN ancestors a ON p.id = a.father_id OR p.id = a.mother_id
    )
    SELECT * FROM ancestors;
END;
$$ LANGUAGE plpgsql;

-- ?? Package Body ??????????????????????????????????????????


