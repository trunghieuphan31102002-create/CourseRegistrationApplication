-- Insert Roles (only if not exists)
INSERT INTO role (role_id, name)
SELECT 1, 'ADMIN' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM role WHERE name = 'ADMIN');

INSERT INTO role (role_id, name)
SELECT 2, 'STUDENT' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM role WHERE name = 'STUDENT');

-- Insert Categories (only if not exists)
INSERT INTO category (id, name)
SELECT 1, 'Khoa Học Máy Tính' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM category WHERE id = 1);

INSERT INTO category (id, name)
SELECT 2, 'Toán Học' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM category WHERE id = 2);

INSERT INTO category (id, name)
SELECT 3, 'Quản Trị Kinh Doanh' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM category WHERE id = 3);

-- Insert Admin user (password = BCrypt of "admin123")
INSERT INTO student (student_id, username, password, email)
SELECT 1, 'admin', '$2a$10$gnKf3BiCGNvlv8RB05m5z.XcUbzziKFWWyV3MTGJOj9OPX5ylzlY2', 'admin@courseregistration.com' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM student WHERE username = 'admin');

-- Assign ADMIN role to admin user
INSERT INTO student_role (student_id, role_id)
SELECT 1, 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM student_role WHERE student_id = 1 AND role_id = 1);

-- Insert 10 sample courses
INSERT INTO course (id, name, image, credits, lecturer, category_id)
SELECT 1, 'Nhập Môn Lập Trình', 'https://images.unsplash.com/photo-1515879218367-8466d910aaa4?w=400&h=180&fit=crop', 3, 'TS. Alan Turing', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM course WHERE id = 1);

INSERT INTO course (id, name, image, credits, lecturer, category_id)
SELECT 2, 'Cấu Trúc Dữ Liệu và Giải Thuật', 'https://images.unsplash.com/photo-1580894742597-87bc8789db3d?w=400&h=180&fit=crop', 4, 'GS. Grace Hopper', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM course WHERE id = 2);

INSERT INTO course (id, name, image, credits, lecturer, category_id)
SELECT 3, 'Hệ Quản Trị Cơ Sở Dữ Liệu', 'https://images.unsplash.com/photo-1544383835-bda2bc66a55d?w=400&h=180&fit=crop', 3, 'TS. Edgar Codd', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM course WHERE id = 3);

INSERT INTO course (id, name, image, credits, lecturer, category_id)
SELECT 4, 'Lập Trình Web với Spring Boot', 'https://images.unsplash.com/photo-1627398242454-45a1465c2479?w=400&h=180&fit=crop', 4, 'TS. James Gosling', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM course WHERE id = 4);

INSERT INTO course (id, name, image, credits, lecturer, category_id)
SELECT 5, 'Nền Tảng Học Máy', 'https://images.unsplash.com/photo-1677442135703-1787eea5ce01?w=400&h=180&fit=crop', 4, 'GS. Andrew Ng', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM course WHERE id = 5);

INSERT INTO course (id, name, image, credits, lecturer, category_id)
SELECT 6, 'Giải Tích Cho Kỹ Sư', 'https://images.unsplash.com/photo-1635070041078-e363dbe005cb?w=400&h=180&fit=crop', 3, 'TS. Leonhard Euler', 2 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM course WHERE id = 6);

INSERT INTO course (id, name, image, credits, lecturer, category_id)
SELECT 7, 'Đại Số Tuyến Tính', 'https://images.unsplash.com/photo-1509228468518-180dd4864904?w=400&h=180&fit=crop', 3, 'GS. Gilbert Strang', 2 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM course WHERE id = 7);

INSERT INTO course (id, name, image, credits, lecturer, category_id)
SELECT 8, 'Xác Suất Thống Kê', 'https://images.unsplash.com/photo-1551288049-bebda4e38f71?w=400&h=180&fit=crop', 3, 'TS. Ronald Fisher', 2 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM course WHERE id = 8);

INSERT INTO course (id, name, image, credits, lecturer, category_id)
SELECT 9, 'Chiến Lược và Quản Lý Kinh Doanh', 'https://images.unsplash.com/photo-1507679799987-c73779587ccf?w=400&h=180&fit=crop', 2, 'GS. Michael Porter', 3 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM course WHERE id = 9);

INSERT INTO course (id, name, image, credits, lecturer, category_id)
SELECT 10, 'Kế Toán Tài Chính', 'https://images.unsplash.com/photo-1554224155-6726b3ff858f?w=400&h=180&fit=crop', 3, 'TS. Benjamin Graham', 3 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM course WHERE id = 10);
