/* =========================================================
   LAB 7 - PHẦN MỞ RỘNG - MySQL (chạy SAU file sql/Lab7.sql)
   Stored procedure dùng cho demo CallableStatement (menu 7)

   Khác bản SQL Server:
     @min_salary FLOAT          -> IN p_min_salary DOUBLE   (không có @, ghi rõ IN / OUT)
     @total INT OUTPUT          -> OUT p_total INT
     CREATE OR ALTER PROCEDURE  -> DROP PROCEDURE IF EXISTS + CREATE PROCEDURE
     AS BEGIN ... END GO        -> BEGIN ... END //   (đổi DELIMITER để dấu ; bên trong không kết thúc lệnh CREATE)
     SELECT @total = COUNT(*)   -> SELECT COUNT(*) INTO p_total
     dbo.sp_...                 -> sp_...   (MySQL không có schema dbo)

   phpMyAdmin (XAMPP): dán vào tab SQL, ô "Delimiter" bên dưới vẫn để ;  – lệnh DELIMITER trong file tự xử lý.
   ========================================================= */
USE lab06_jdbc;

DROP PROCEDURE IF EXISTS sp_employee_by_salary_range;

DELIMITER //

CREATE PROCEDURE sp_employee_by_salary_range(
    IN  p_min_salary DOUBLE,
    IN  p_max_salary DOUBLE,
    OUT p_total      INT          -- tham số OUT: trả số lượng tìm được về cho Java
)
BEGIN
    SELECT id, name, salary
    FROM employee
    WHERE salary BETWEEN p_min_salary AND p_max_salary
    ORDER BY salary DESC;

    SELECT COUNT(*) INTO p_total
    FROM employee
    WHERE salary BETWEEN p_min_salary AND p_max_salary;
END //

DELIMITER ;

/* Thử trong MySQL Workbench / phpMyAdmin:
   CALL sp_employee_by_salary_range(15000000, 20000000, @t);
   SELECT @t AS total;        -- 3
*/
