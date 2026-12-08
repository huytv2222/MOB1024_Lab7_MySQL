/* ===============================
   LAB 7 - MySQL SCRIPT
   (bản MySQL của Resources/Lab7.sql – cùng database, bảng, dữ liệu mẫu với bản SQL Server)

   Chạy được trên MySQL 8.0+ (MySQL Workbench) và MariaDB 10.4+ (XAMPP / phpMyAdmin).
   Lab 7 dùng CHUNG database lab06_jdbc với Lab 6: script này KHÔNG xóa database,
   chỉ tạo database nếu chưa có rồi tạo lại bảng employee.
   Khác bản SQL Server:
     IDENTITY(1,1)      -> AUTO_INCREMENT
     NVARCHAR, N'...'   -> VARCHAR + database utf8mb4 (lưu được tiếng Việt)
     FLOAT              -> DOUBLE  (FLOAT của MySQL chỉ 4 byte, dễ sai số)
     IF OBJECT_ID(...)  -> DROP TABLE IF EXISTS
     GO                 -> ;
   =============================== */

/* ===============================
   TẠO DATABASE (nếu chưa có)
   =============================== */
CREATE DATABASE IF NOT EXISTS lab06_jdbc CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE lab06_jdbc;

/* ===============================
   XÓA BẢNG NẾU ĐÃ TỒN TẠI
   =============================== */
DROP TABLE IF EXISTS employee;

/* ===============================
   TẠO BẢNG EMPLOYEE
   ENGINE=InnoDB: bắt buộc để có transaction (commit / rollback) – là mặc định từ MySQL 5.5
   =============================== */
CREATE TABLE employee (
    id     INT AUTO_INCREMENT PRIMARY KEY,
    name   VARCHAR(100) NOT NULL,
    salary DOUBLE       NOT NULL
) ENGINE = InnoDB;

/* ===============================
   CHÈN DỮ LIỆU MẪU (5 BẢN GHI)
   =============================== */
INSERT INTO employee (name, salary) VALUES
('Nguyễn Văn A', 12000000),
('Trần Thị B', 15000000),
('Lê Văn C', 18000000),
('Phạm Thị D', 20000000),
('Hoàng Văn E', 22000000);

/* ===============================
   KIỂM TRA DỮ LIỆU
   =============================== */
SELECT * FROM employee;
