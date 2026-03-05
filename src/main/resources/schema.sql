-- For Oracle Database
-- You need to run these queries manually in your database client.

-- Create Sequence for Board ID
CREATE SEQUENCE board_seq
    START WITH 1
    INCREMENT BY 1
    NOCACHE
    NOCYCLE;

-- Create Board Table
CREATE TABLE board (
    id NUMBER PRIMARY KEY,
    title VARCHAR2(255) NOT NULL,
    author VARCHAR2(100) NOT NULL,
    content CLOB,
    password VARCHAR2(100) NOT NULL,
    created_at TIMESTAMP DEFAULT SYSTIMESTAMP,
    views NUMBER DEFAULT 0
);

-- To add the views column to an existing table
-- ALTER TABLE board ADD views NUMBER DEFAULT 0;