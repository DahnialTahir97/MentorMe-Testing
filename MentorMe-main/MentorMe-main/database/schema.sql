CREATE DATABASE IF NOT EXISTS mentorme_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE mentorme_db;

CREATE TABLE IF NOT EXISTS faculty (
  faculty_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL
);
CREATE TABLE IF NOT EXISTS users (
  user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  full_name VARCHAR(100) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  role VARCHAR(20) NOT NULL,
  faculty_id BIGINT NULL,
  CONSTRAINT fk_users_faculty FOREIGN KEY (faculty_id) REFERENCES faculty(faculty_id)
);
CREATE TABLE IF NOT EXISTS tutor_profile (
  tutor_profile_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT NOT NULL UNIQUE,
  bio TEXT,
  hourly_rate DECIMAL(8,2),
  CONSTRAINT fk_tutor_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS subject (
  subject_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  subject_code VARCHAR(20) NOT NULL,
  subject_name VARCHAR(100) NOT NULL,
  faculty_id BIGINT,
  CONSTRAINT fk_subject_faculty FOREIGN KEY (faculty_id) REFERENCES faculty(faculty_id)
);
CREATE TABLE IF NOT EXISTS tutor_subject (
  tutor_subject_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  tutor_profile_id BIGINT NOT NULL,
  subject_id BIGINT NOT NULL,
  CONSTRAINT fk_ts_profile FOREIGN KEY (tutor_profile_id) REFERENCES tutor_profile(tutor_profile_id) ON DELETE CASCADE,
  CONSTRAINT fk_ts_subject FOREIGN KEY (subject_id) REFERENCES subject(subject_id),
  UNIQUE KEY uq_tutor_subject (tutor_profile_id, subject_id)
);
CREATE TABLE IF NOT EXISTS availability (
  availability_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  tutor_profile_id BIGINT NOT NULL,
  day_of_week VARCHAR(15),
  start_time TIME,
  end_time TIME,
  CONSTRAINT fk_availability_profile FOREIGN KEY (tutor_profile_id) REFERENCES tutor_profile(tutor_profile_id) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS booking (
  booking_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  student_id BIGINT NOT NULL,
  tutor_profile_id BIGINT NOT NULL,
  availability_id BIGINT NULL,
  session_date DATE,
  status VARCHAR(20),
  CONSTRAINT fk_booking_student FOREIGN KEY (student_id) REFERENCES users(user_id),
  CONSTRAINT fk_booking_tutor FOREIGN KEY (tutor_profile_id) REFERENCES tutor_profile(tutor_profile_id),
  CONSTRAINT fk_booking_availability FOREIGN KEY (availability_id) REFERENCES availability(availability_id)
);
CREATE TABLE IF NOT EXISTS review (
  review_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  booking_id BIGINT NOT NULL,
  rating INT,
  comment TEXT,
  CONSTRAINT fk_review_booking FOREIGN KEY (booking_id) REFERENCES booking(booking_id) ON DELETE CASCADE
);

INSERT INTO faculty(name)
SELECT 'Faculty of Computer and Mathematical Sciences'
WHERE NOT EXISTS (SELECT 1 FROM faculty WHERE name='Faculty of Computer and Mathematical Sciences');
INSERT INTO faculty(name)
SELECT 'Faculty of Business and Management'
WHERE NOT EXISTS (SELECT 1 FROM faculty WHERE name='Faculty of Business and Management');
INSERT INTO faculty(name)
SELECT 'Faculty of Information Management'
WHERE NOT EXISTS (SELECT 1 FROM faculty WHERE name='Faculty of Information Management');
INSERT INTO faculty(name)
SELECT 'Faculty of Engineering'
WHERE NOT EXISTS (SELECT 1 FROM faculty WHERE name='Faculty of Engineering');
