-- ============================================================================
-- PHASE 2: DATABASE CREATION AND DATA PREPARATION FOR BDDCMS
-- ============================================================================
-- This phase includes:
-- 1. DDL: Database and table creation with constraints
-- 2. DML: Sample data insertion, updates, and deletions
-- 3. Data cleaning: Duplicate prevention, constraint validation
-- 4. NULL handling: Demonstration of optional fields
-- 5. Basic queries: SELECT, WHERE, ORDER BY
-- 6. Aggregate functions: COUNT, SUM, AVG
-- ============================================================================

-- ============================================================================
-- PART 1: DDL - CREATE DATABASE AND TABLES
-- ============================================================================

CREATE DATABASE bddcms_db;

USE bddcms_db;

-- Drop existing objects to ensure clean state
DROP TABLE IF EXISTS DONATION_TRANSACTION;
DROP TABLE IF EXISTS ALLOCATION;
DROP TABLE IF EXISTS DONATION;
DROP TABLE IF EXISTS DONATION_CAMP;
DROP TABLE IF EXISTS DONOR;

-- Table 1: DONOR
-- Contains donor information with blood group validation and eligibility status
CREATE TABLE DONOR (
  donor_id INT PRIMARY KEY,
  donor_name VARCHAR(30) NOT NULL,
  phone VARCHAR(15) NOT NULL,
  email VARCHAR(50) UNIQUE,
  blood_group VARCHAR(5) NOT NULL,
  eligibility_status VARCHAR(15) NOT NULL DEFAULT 'Eligible',
  CONSTRAINT chk_donor_blood_group CHECK (blood_group IN ('A+','A-','B+','B-','AB+','AB-','O+','O-'))
);

-- Table 2: DONATION_CAMP
-- Contains information about blood donation camps
CREATE TABLE DONATION_CAMP (
  camp_id INT PRIMARY KEY,
  camp_name VARCHAR(50) NOT NULL,
  camp_date DATE NOT NULL,
  location VARCHAR(100) NOT NULL,
  organizer VARCHAR(80) NOT NULL
);

-- Table 3: DONATION
-- Links donors to camps and records donation details
CREATE TABLE DONATION (
  donation_id INT PRIMARY KEY,
  donor_id INT NOT NULL,
  camp_id INT NOT NULL,
  donation_date DATE NOT NULL,
  units_donated DECIMAL(4,2) NOT NULL,
  screening_status VARCHAR(20) NOT NULL,
  CONSTRAINT fk_donation_donor FOREIGN KEY (donor_id) REFERENCES DONOR(donor_id),
  CONSTRAINT fk_donation_camp FOREIGN KEY (camp_id) REFERENCES DONATION_CAMP(camp_id),
  CONSTRAINT chk_donation_units CHECK (units_donated > 0),
  CONSTRAINT chk_screening CHECK (screening_status IN ('Passed','Pending','Rejected'))
);

-- Table 4: ALLOCATION
-- Records allocation of donated blood units to recipients
CREATE TABLE ALLOCATION (
  allocation_id INT PRIMARY KEY,
  donation_id INT NOT NULL,
  allocation_date DATE NOT NULL,
  units_allocated DECIMAL(4,2) NOT NULL,
  allocation_status VARCHAR(20) NOT NULL,
  recipient_name VARCHAR(100),
  CONSTRAINT fk_allocation_donation FOREIGN KEY (donation_id) REFERENCES DONATION(donation_id),
  CONSTRAINT chk_allocation_units CHECK (units_allocated > 0),
  CONSTRAINT chk_allocation_status CHECK (allocation_status IN ('Requested','Approved','Completed','Cancelled'))
);

-- Table 5: DONATION_TRANSACTION
-- Tracks the transaction history of allocated blood units
CREATE TABLE DONATION_TRANSACTION (
  transaction_id INT PRIMARY KEY,
  allocation_id INT NOT NULL,
  transaction_date DATE NOT NULL,
  transaction_type VARCHAR(30) NOT NULL,
  units DECIMAL(4,2) NOT NULL,
  remarks VARCHAR(150),
  CONSTRAINT fk_transaction_allocation FOREIGN KEY (allocation_id) REFERENCES ALLOCATION(allocation_id),
  CONSTRAINT chk_transaction_units CHECK (units > 0)
