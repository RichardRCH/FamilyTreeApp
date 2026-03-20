-- ============================================================
-- schema.sql
-- PostgreSQL DDL – Family Tree Application
-- Run this script once to set up the schema.
-- ============================================================

-- Tables (SERIAL provides auto-increment IDs, no separate sequences needed)

CREATE TABLE ft_category (
    id          SERIAL       PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    CONSTRAINT uq_category_name UNIQUE (name)
);

CREATE TABLE ft_person (
    id            SERIAL       PRIMARY KEY,
    first_name    VARCHAR(100) NOT NULL,
    last_name     VARCHAR(100) NOT NULL,
    category_id   INTEGER      NOT NULL,
    date_of_birth DATE,
    date_of_death DATE,
    country       VARCHAR(100),
    city          VARCHAR(100),
    father_id     INTEGER,
    mother_id     INTEGER,
    CONSTRAINT fk_person_cat  FOREIGN KEY (category_id) REFERENCES ft_category(id),
    CONSTRAINT fk_father      FOREIGN KEY (father_id)   REFERENCES ft_person(id),
    CONSTRAINT fk_mother      FOREIGN KEY (mother_id)   REFERENCES ft_person(id)
);

-- Seed data – default categories

INSERT INTO ft_category (name, description) VALUES ('Father', 'Biological or adoptive father');
INSERT INTO ft_category (name, description) VALUES ('Mother', 'Biological or adoptive mother');
INSERT INTO ft_category (name, description) VALUES ('Child',  'Son or daughter');
