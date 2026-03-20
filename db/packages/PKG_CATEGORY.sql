-- ============================================================
-- packages/fn_category.sql
-- PostgreSQL functions – Category CRUD (optional)
-- ============================================================

-- PostgreSQL functions – Category CRUD
-- Note: the Java DAO layer uses JdbcTemplate with plain SQL directly.
-- These functions are optional database-side equivalents.

CREATE OR REPLACE FUNCTION fn_insert_category(
    p_name        VARCHAR,
    p_description VARCHAR
) RETURNS INTEGER AS $$
DECLARE
    v_id INTEGER;
BEGIN
    INSERT INTO ft_category (name, description) VALUES (p_name, p_description) RETURNING id INTO v_id;
    RETURN v_id;
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_update_category(
    p_id          INTEGER,
    p_name        VARCHAR,
    p_description VARCHAR
) RETURNS VOID AS $$
BEGIN
    UPDATE ft_category SET name = p_name, description = p_description WHERE id = p_id;
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_delete_category(
    p_id INTEGER
) RETURNS VOID AS $$
BEGIN
    IF EXISTS (SELECT 1 FROM ft_person WHERE category_id = p_id) THEN
        RAISE EXCEPTION 'Category % is in use and cannot be deleted.', p_id;
    END IF;
    DELETE FROM ft_category WHERE id = p_id;
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_get_category(p_id INTEGER)
RETURNS TABLE (id INTEGER, name VARCHAR, description VARCHAR) AS $$
BEGIN
    RETURN QUERY SELECT c.id::INTEGER, c.name, c.description FROM ft_category c WHERE c.id = p_id;
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_get_all_categories()
RETURNS TABLE (id INTEGER, name VARCHAR, description VARCHAR) AS $$
BEGIN
    RETURN QUERY SELECT c.id::INTEGER, c.name, c.description FROM ft_category c ORDER BY c.name;
END;
$$ LANGUAGE plpgsql;

