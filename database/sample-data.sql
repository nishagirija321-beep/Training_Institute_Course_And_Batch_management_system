USE training_institute;
INSERT IGNORE INTO courses(course_code,title,category,duration_hours,fee,description,active) VALUES
('PY-101','Python Programming','Programming',40,6000,'Python fundamentals and problem solving',TRUE),
('JAVA-201','Java Full Stack','Programming',80,12000,'Java, Spring Boot and web development',TRUE),
('SQL-101','Database Management','Database',30,4500,'SQL and relational database concepts',TRUE);
INSERT IGNORE INTO trainers(trainer_code,full_name,email,phone,expertise,active) VALUES
('TR-001','Anil Kumar','anil@example.com','9876500001','Python',TRUE),
('TR-002','Meera Rao','meera@example.com','9876500002','Java and Spring Boot',TRUE);
INSERT IGNORE INTO students(student_code,full_name,email,phone,qualification,registration_date,status) VALUES
('ST-001','Aarav Sharma','aarav@example.com','9876500101','BCA','2026-12-01','ACTIVE'),
('ST-002','Diya Nair','diya@example.com','9876500102','BSc','2026-12-02','ACTIVE'),
('ST-003','Kabir Das','kabir@example.com','9876500103','BE','2026-12-03','ACTIVE');
INSERT IGNORE INTO batches(batch_code,course_id,trainer_id,start_date,end_date,mode,capacity,status)
SELECT 'B-PY-01',c.course_id,t.trainer_id,'2027-01-05','2027-03-05','OFFLINE',25,'RUNNING'
FROM courses c JOIN trainers t WHERE c.course_code='PY-101' AND t.trainer_code='TR-001';
