# MOB1024 – Lab 7: JDBC nâng cao – bản **MySQL** (bản DEMO trên lớp)

> Dành cho sinh viên dùng **MySQL** (MySQL Workbench) hoặc **XAMPP** (MariaDB / phpMyAdmin) thay cho SQL Server.
> Nội dung, cấu trúc project và các `TODO` **giống hệt** bản SQL Server; chỉ khác driver, URL kết nối, script SQL và cách viết stored procedure.
>
> Đã có sẵn: driver `lib/mysql-connector-j-26.10.0.jar` (đã khai báo trong `.classpath`), `DBConnect` (làm xong ở Lab 6, dùng lại nguyên), entity `Employee`, `Main` (menu 8 chức năng, chỉ gọi repository), `sql/Lab7.sql` (bảng + dữ liệu mẫu), `sql/Lab7_mo_rong.sql` (stored procedure).
> **Chưa có:** toàn bộ code JDBC trong `EmployeeRepository`. Tìm các chỗ `TODO (DEMO Bài x)` / `TODO (DEMO Mở rộng – menu x)` để code.
> Project biên dịch và chạy được ngay: menu chạy bình thường, các method chưa code in "chưa cài đặt" và trả về giá trị rỗng.

## Bắt đầu
```bash
git clone https://github.com/huytv2222/MOB1024_Lab7_MySQL.git
```
- Clone vào thư mục **không dấu, không khoảng trắng** (vd `D:\Java2\MOB1024_Lab7_MySQL`).
- **Eclipse:** *File → Import → Existing Projects into Workspace* → chọn thư mục vừa clone.
- **IntelliJ:** *Open* thư mục → *Project Structure → Libraries → + → Java* → chọn `lib/mysql-connector-j-26.10.0.jar`; đánh dấu `src` là *Sources Root*.
- **VS Code** (Extension Pack for Java): mở thư mục, `lib/` được tự nhận trong *Referenced Libraries*.
- Cần JDK 17 trở lên. Cần **MySQL 8.0+** hoặc **MariaDB 10.4+** (XAMPP 7.4 trở lên).

## Cấu trúc project
```
MOB1024_Lab7_MySQL/
├── lib/mysql-connector-j-26.10.0.jar      driver MySQL (có sẵn)
├── sql/Lab7.sql                           tạo bảng employee + 5 dòng mẫu trong DB lab06_jdbc (MySQL)
├── sql/Lab7_mo_rong.sql                   stored procedure cho menu 7 (MySQL)
└── src/
    ├── connect/DBConnect.java             có sẵn – dùng lại từ Lab 6
    ├── entity/Employee.java               có sẵn – Bài 2
    ├── repository/EmployeeRepository.java TODO Bài 3: mapRow, getAll, insert, update, delete
    │                                      TODO Bài 4: findById
    │                                      TODO Mở rộng: searchByName, findBySalaryRange, raiseSalaries
    └── main/Main.java                     có sẵn – menu, không có câu SQL nào
```

## Chuẩn bị database
1. Chạy `sql/Lab7.sql`, rồi `sql/Lab7_mo_rong.sql` (nếu demo phần mở rộng):
   - **MySQL Workbench:** *File → Open SQL Script* → chọn file → bấm ⚡ (*Execute*, Ctrl+Shift+Enter).
   - **XAMPP:** bật **MySQL** trong XAMPP Control Panel → mở `http://localhost/phpmyadmin` → tab *SQL* (hoặc *Import*) → dán / chọn file → *Go*.
2. Lab 7 dùng **chung database** `lab06_jdbc` với Lab 6. `Lab7.sql` chỉ tạo database nếu chưa có, **không xóa** bảng `student`, `tree` của Lab 6.
3. Sửa `USER` / `PASSWORD` trong `DBConnect` cho đúng máy (XAMPP: `PASSWORD = ""`), chạy `DBConnect.main()` → *Kết nối thành công tới database: lab06_jdbc*.

> Lỗi kết nối hay gặp: `Access denied for user 'root'@'localhost'` (sai mật khẩu) · `Unknown database 'lab06_jdbc'` (chưa chạy `Lab7.sql`) · `Communications link failure` (MySQL chưa chạy: *Services* → **MySQL80** → *Start*, hoặc bấm *Start* trong XAMPP) · `No suitable driver found` (jar chưa có trong Build Path).

## Khác gì bản SQL Server?
| | SQL Server | MySQL |
|---|---|---|
| Driver (`lib/`) | `mssql-jdbc-12.6.3.jre11.jar` | `mysql-connector-j-26.10.0.jar` |
| URL | `jdbc:sqlserver://localhost:1433;databaseName=lab06_jdbc;…` | `jdbc:mysql://localhost:3306/lab06_jdbc?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Ho_Chi_Minh` |
| User mặc định | `sa` | `root` (XAMPP: mật khẩu rỗng) |
| Cột tự tăng | `INT IDENTITY(1,1)` | `INT AUTO_INCREMENT` |
| Chuỗi tiếng Việt | `NVARCHAR`, `N'...'` | `VARCHAR` + database `utf8mb4` |
| Số thực | `FLOAT` | `DOUBLE` |
| Gọi procedure từ Java | `{call dbo.sp_employee_by_salary_range(?, ?, ?)}` | `{call sp_employee_by_salary_range(?, ?, ?)}` (không có `dbo.`) |
| Công cụ | SSMS | MySQL Workbench / phpMyAdmin |

**Code Java không đổi:** `Statement`, `PreparedStatement`, `CallableStatement`, `registerOutParameter`, `addBatch` / `executeBatch`, `setAutoCommit` / `commit` / `rollback` dùng y hệt. Transaction chạy được vì bảng dùng `ENGINE = InnoDB` (mặc định từ MySQL 5.5).

### Stored procedure: SQL Server ↔ MySQL
```sql
-- SQL Server (Resources/Lab7_mo_rong.sql)            -- MySQL (sql/Lab7_mo_rong.sql)
CREATE OR ALTER PROCEDURE                              DROP PROCEDURE IF EXISTS sp_employee_by_salary_range;
    dbo.sp_employee_by_salary_range                    DELIMITER //
    @min_salary FLOAT,                                 CREATE PROCEDURE sp_employee_by_salary_range(
    @max_salary FLOAT,                                     IN  p_min_salary DOUBLE,
    @total INT OUTPUT                                      IN  p_max_salary DOUBLE,
AS                                                         OUT p_total      INT)
BEGIN                                                  BEGIN
    SET NOCOUNT ON;                                        SELECT id, name, salary FROM employee
    SELECT id, name, salary FROM employee                  WHERE salary BETWEEN p_min_salary AND p_max_salary
    WHERE salary BETWEEN @min_salary AND @max_salary       ORDER BY salary DESC;
    ORDER BY salary DESC;                                  SELECT COUNT(*) INTO p_total FROM employee
    SELECT @total = COUNT(*) FROM employee                 WHERE salary BETWEEN p_min_salary AND p_max_salary;
    WHERE salary BETWEEN @min_salary AND @max_salary;  END //
END                                                    DELIMITER ;
GO
```
- Tham số không có `@`, ghi rõ `IN` / `OUT`. Gán OUT bằng `SELECT ... INTO p_total`.
- `DELIMITER //` để các dấu `;` bên trong thân procedure không kết thúc lệnh `CREATE`.
- Thử trong Workbench: `CALL sp_employee_by_salary_range(15000000, 20000000, @t); SELECT @t;` → `3`.

---

## Kịch bản demo gợi ý

### Bài 1 + 2 – Kết nối & Entity (4đ) – ôn nhanh
1. Chạy `Lab7.sql`, chạy `DBConnect.main()`.
2. Mở `Employee.java`: 3 constructor – rỗng / **không id** (thêm mới, id do AUTO_INCREMENT sinh) / đủ (đọc từ DB).
3. Chạy `Main` **trước khi code** → menu chạy được nhưng mọi chức năng báo "chưa cài đặt".

### Bài 3 – CRUD trong EmployeeRepository (3đ)
1. `mapRow()` → `getAll()` bằng **`Statement` thường** (câu không có tham số). Chạy menu 1 → 5 nhân viên.
2. `insert()`: `RETURN_GENERATED_KEYS` + `getGeneratedKeys()`. In thử `rows` cho SV thấy `executeUpdate()` trả về **1**, không phải bảng. Chạy menu 2 → id mới = 6.
3. `update()`, `delete()`: cùng một khuôn, chỉ khác câu SQL. Chạy menu 4 với id = 99 → không có exception, `executeUpdate()` = 0 → "Không có nhân viên id = 99".
4. Mở Workbench / phpMyAdmin `SELECT * FROM employee;` sau mỗi thao tác.
> Câu hỏi: *SELECT khác INSERT/UPDATE/DELETE ở chỗ nào?* · *Vì sao phải kiểm tra giá trị trả về của `executeUpdate()`?* · *Xóa id 5 rồi thêm mới, id mới là 5 hay 7?* (AUTO_INCREMENT không dùng lại số cũ)

### Bài 4 – Tìm theo mã (1đ)
1. Code `findById()`: `if (rs.next())` (tối đa 1 dòng) thay vì `while`; không thấy → `null`.
2. Chạy menu 5 với id có và không có. Chạy menu 3 (Cập nhật) để thấy Main dùng `findById` báo "Không tồn tại" **trước** khi gọi `update`.

### Phần mở rộng (điểm cộng khi vấn đáp)
| Menu | Method | Điểm nhấn khi demo |
|---|---|---|
| 6 | `searchByName` | `%` ghép vào **giá trị** của `setString`, không ghép vào câu SQL |
| 7 | `findBySalaryRange` | Chạy `sql/Lab7_mo_rong.sql` trước. `CallableStatement` + `registerOutParameter`; OUT chỉ đọc được **sau** khi đọc hết ResultSet |
| 8 | `raiseSalaries` | `setAutoCommit(false)` → `addBatch` → `executeBatch` → `commit` / `rollback`. Nhập `1,2` → commit; nhập `1,99` → rollback, id 1 **không** được tăng. Thử bỏ `setAutoCommit(false)` → id 1 bị tăng dù id 99 lỗi |

> Muốn đưa dữ liệu về 5 dòng ban đầu: chạy lại `sql/Lab7.sql`.

### Bài 5 – Nhờ AI chấm điểm (2đ)
Gửi `EmployeeRepository.java` + `Main.java` vừa code với prompt:
> *"Chấm điểm (thang 10) và nhận xét code JDBC sau theo: dùng PreparedStatement, xử lý SQLException, đóng tài nguyên, tách tầng Repository, kiểm tra kết quả executeUpdate. Đề xuất cải thiện."*

Cùng SV đối chiếu góp ý của AI: try-with-resources, kiểm tra `> 0`, không nối chuỗi SQL, không SQL trong Main, transaction cho thao tác nhiều bước.

---
<sub>Driver MySQL Connector/J © Oracle, giấy phép GPLv2 kèm Universal FOSS Exception – tải từ Maven Central (`com.mysql:mysql-connector-j:26.10.0`).</sub>
