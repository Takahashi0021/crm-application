TRUNCATE TABLE request_operators CASCADE;
TRUNCATE TABLE application_requests CASCADE;
TRUNCATE TABLE operators CASCADE;
TRUNCATE TABLE courses CASCADE;

INSERT INTO courses (name, description, price) VALUES
('Java Programming', 'Learn Java from basics to advanced', 299),
('Web Development', 'Full-stack web development course', 399),
('Data Science', 'Data analysis and machine learning', 499),
('Mobile Development', 'Android and iOS app development', 449);

INSERT INTO operators (name, surname, department) VALUES
('John', 'Smith', 'IT'),
('Maria', 'Garcia', 'Marketing'),
('David', 'Johnson', 'IT'),'Sarah', 'Williams', 'Praja');

INSERT INTO application_requests (user_name, commentary, phone, handled, course_id) VALUES
('Alice Johnson', 'Interested in backend development', '+1234567890', false, 1),
('Bob Brown', 'Want to learn frontend', '+0987654321', true, 2),
('Carol White', 'Data analysis course inquiry', '+1122334455', true, 3);