-- ============================================
-- Expense Management System (EMS) - SQL Script
-- ============================================

CREATE DATABASE IF NOT EXISTS ems_db;
USE ems_db;

-- -----------------------------------------------
-- Table: user
-- -----------------------------------------------
CREATE TABLE IF NOT EXISTS user (
    user_id     INT          NOT NULL AUTO_INCREMENT,
    first_name  VARCHAR(100) NOT NULL,
    last_name   VARCHAR(100) NOT NULL,
    email       VARCHAR(150) NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL,
    profile_img VARCHAR(255) DEFAULT NULL,
    PRIMARY KEY (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- -----------------------------------------------
-- Table: expense
-- -----------------------------------------------
CREATE TABLE IF NOT EXISTS expense (
    expense_id  INT           NOT NULL AUTO_INCREMENT,
    type        VARCHAR(50)   NOT NULL,
    title       VARCHAR(200)  NOT NULL,
    description TEXT          DEFAULT NULL,
    amount      DOUBLE        NOT NULL,
    date        DATE          NOT NULL,
    user_id     INT           NOT NULL,
    PRIMARY KEY (expense_id),
    CONSTRAINT fk_expense_user
        FOREIGN KEY (user_id) REFERENCES user(user_id)
        ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
