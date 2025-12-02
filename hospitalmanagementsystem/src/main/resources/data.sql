INSERT INTO patient (name,gender,birth_date,email,blood_group)
VALUES
('Aarav Sharma','Male','1991-05-10','aarav1.sharma@example.com','O_Positive'),
('Aarav Kumar','Male','1992-05-10','aarav2.sharma@example.com','A_Positive'),
('Aaditya','Male','1993-05-10','aarav3.sharma@example.com','A_Positive'),
('Aayush Sharma','Male','1994-05-10','aarav4.sharma@example.com','AB_Positive'),
('Aakash Sharma','Male','1995-05-10','aarav5.sharma@example.com','O_Positive');

INSERT INTO doctor (name, specialization, email)
VALUES
    ('Dr. Rakesh Mehta', 'Cardiology', 'rakesh.mehta@example.com'),
    ('Dr. Sneha Kapoor', 'Dermatology', 'sneha.kapoor@example.com'),
    ('Dr. Arjun Nair', 'Orthopedics', 'arjun.nair@example.com');


    INSERT INTO appointment (appointment_time, reason, doctor_id, patient_id)
    VALUES
      ('2025-07-01 10:30:00', 'General Checkup', 1, 2),
      ('2025-07-02 11:00:00', 'Skin Rash', 2, 2),
      ('2025-07-03 09:45:00', 'Knee Pain', 3, 3),
      ('2025-07-04 14:00:00', 'Follow-up Visit', 1, 1),
      ('2025-07-05 16:15:00', 'Consultation', 1, 4),
      ('2025-07-06 08:30:00', 'Allergy Treatment', 2, 5);
