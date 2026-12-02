 create database finaltest;
 use finaltest;
 create table user(
	id int auto_increment primary key, 
    full_name varchar(100) not null, 
    email varchar(100) not null unique, 
    password varchar(255) not null, 
    exp_in_year tinyint unsigned default 0, 
    pro_skill varchar(255), 
    project_id int, 
    role ENUM('ADMIN', 'EMPLOYEE', 'MANAGER') DEFAULT 'EMPLOYEE'
);

INSERT INTO `user` (`full_name`, `email`, `password`, `exp_in_year`, `pro_skill`, `project_id`, `role`)
VALUES 
('System Administrator', 'admin@vti.com.vn', 'Admin123', NULL, NULL, NULL, 'ADMIN'),
('Nguyen Van Quan Ly', 'manager1@vti.com.vn', '123456', 5, NULL, 101, 'MANAGER'),
('Tran Thi Truong Phong', 'manager2@vti.com.vn', '123456', 7, NULL, 102, 'MANAGER'),
('Le Van Nhan Vien', 'dev.le@vti.com.vn', '123456', NULL, 'Java, Spring Boot, MySQL', 101, 'EMPLOYEE'),
('Pham Thi Tester', 'test.pham@vti.com.vn', '123456', NULL, 'Manual Test, Selenium', 101, 'EMPLOYEE'),
('Hoang Van Database', 'db.hoang@vti.com.vn', '123456', NULL, 'SQL Server, MySQL, Redis', 102, 'EMPLOYEE');