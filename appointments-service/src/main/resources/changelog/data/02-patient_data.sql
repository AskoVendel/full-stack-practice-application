--liquibase formatted sql
--changeset Asko:01-patient_data.sql

INSERT INTO patient(first_name, last_name)
VALUES ('John', 'One');
INSERT INTO patient(first_name, last_name)
VALUES ('Jane', 'Two');
INSERT INTO patient(first_name, last_name)
VALUES ('Jack', 'Three');
INSERT INTO patient(first_name, last_name)
VALUES ('James', 'Four');
INSERT INTO patient(first_name, last_name)
VALUES ('Jill', 'Five');




