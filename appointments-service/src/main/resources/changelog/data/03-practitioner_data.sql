--liquibase formatted sql
--changeset Asko:01-practitioner_data.sql

INSERT INTO practitioner (name)
VALUES ('Dr One');
INSERT INTO practitioner (name)
VALUES ('Dr Two');
INSERT INTO practitioner (name)
VALUES ('Dr Three');