package repository;

import entity.Employee;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Bài 3, 4 + mở rộng – nơi DUY NHẤT chứa câu SQL của bảng employee(id INT AUTO_INCREMENT PK, name VARCHAR(100), salary DOUBLE).
 *
 * Khuôn chung (giống Lab 6):
 *   ① String sql = "... ? ...";
 *   ② try (Connection conn = DBConnect.getConnection();
 *   ③      PreparedStatement ps = conn.prepareStatement(sql)) {
 *   ④     ps.setXxx(1, ...);                                   dấu ? đếm từ 1
 *   ⑤     SELECT                 -> ps.executeQuery()  -> ResultSet (bảng dữ liệu)
 *         INSERT/UPDATE/DELETE   -> ps.executeUpdate() -> int (SỐ DÒNG BỊ ẢNH HƯỞNG)
 *   ⑥ } catch (SQLException ex) { in lỗi }                     try-with-resources tự đóng rs -> ps -> conn
 *
 * Import cần thêm khi code: connect.DBConnect, java.sql.Connection, java.sql.PreparedStatement,
 *                           java.sql.Statement, java.sql.CallableStatement, java.sql.Types
 */
public class EmployeeRepository {

    /**
     * TODO (DEMO Bài 3 – bước 1):
     *   return new Employee(rs.getInt("id"), rs.getString("name"), rs.getDouble("salary"));
     *   (salary NOT NULL nên getDouble an toàn – khác cột gpa của Lab 6)
     */
    private Employee mapRow(ResultSet rs) throws SQLException {
        // TODO: ánh xạ 1 dòng -> Employee
        
        return null;
    }

    /**
     * Lấy toàn bộ nhân viên.
     *
     * TODO (DEMO Bài 3 – bước 2): câu SQL KHÔNG có tham số -> minh họa Statement thường
     *   String sql = "SELECT id, name, salary FROM employee ORDER BY id";
     *   try (Connection conn = DBConnect.getConnection();
     *        Statement st = conn.createStatement();
     *        ResultSet rs = st.executeQuery(sql)) {
     *       while (rs.next()) list.add(mapRow(rs));
     *   } catch (SQLException e) { System.out.println("Lỗi lấy danh sách: " + e.getMessage()); }
     *   Hỏi SV: khi nào Statement thường KHÔNG an toàn? (khi nối chuỗi dữ liệu người dùng nhập vào SQL)
     */
    public List<Employee> getAll() {
        List<Employee> list = new ArrayList<>();
        // TODO: SELECT toàn bộ
        System.out.println("(Bài 3 – getAll() chưa cài đặt)");
        return list;
    }

    /**
     * Thêm nhân viên mới. Trả về id mới, -1 nếu lỗi.
     *
     * TODO (DEMO Bài 3 – bước 3):
     *   1. sql = "INSERT INTO employee (name, salary) VALUES (?, ?)"
     *   2. conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)   // xin trả lại id AUTO_INCREMENT vừa sinh
     *   3. ps.setString(1, e.getName()); ps.setDouble(2, e.getSalary());
     *   4. int rows = ps.executeUpdate();                                  // in rows ra cho SV thấy = 1
     *   5. if (rows > 0) try (ResultSet keys = ps.getGeneratedKeys()) { if (keys.next()) { e.setId(keys.getInt(1)); return e.getId(); } }
     */
    public int insert(Employee e) {
        // TODO: INSERT + lấy id mới
        System.out.println("(Bài 3 – insert() chưa cài đặt)");
        return -1;
    }

    /**
     * TODO (DEMO Bài 3 – bước 4):
     *   sql = "UPDATE employee SET name = ?, salary = ? WHERE id = ?"
     *   ps.setString(1, ...); ps.setDouble(2, ...); ps.setInt(3, e.getId());   // id ở WHERE là dấu ? CUỐI
     *   return ps.executeUpdate() > 0;
     *   Hỏi SV: id không tồn tại thì có SQLException không? (KHÔNG – chỉ trả về 0, nên phải kiểm tra > 0)
     */
    public boolean update(Employee e) {
        // TODO: UPDATE
        System.out.println("(Bài 3 – update() chưa cài đặt)");
        return false;
    }

    /**
     * TODO (DEMO Bài 3 – bước 4):
     *   sql = "DELETE FROM employee WHERE id = ?"; ps.setInt(1, id); return ps.executeUpdate() > 0;
     *   Hỏi SV: quên WHERE thì executeUpdate() trả về bao nhiêu? (số dòng của CẢ bảng – xóa sạch)
     */
    public boolean delete(int id) {
        // TODO: DELETE
        System.out.println("(Bài 3 – delete() chưa cài đặt)");
        return false;
    }

    /**
     * Bài 4: tìm theo mã. Không thấy trả về null.
     *
     * TODO (DEMO Bài 4):
     *   sql = "SELECT id, name, salary FROM employee WHERE id = ?"
     *   ps.setInt(1, id);
     *   try (ResultSet rs = ps.executeQuery()) { if (rs.next()) return mapRow(rs); }   // if, không phải while
     *   (Main dùng method này trước khi Cập nhật để báo "Không tồn tại" sớm)
     */
    public Employee findById(int id) {
        // TODO: tìm theo id
        System.out.println("(Bài 4 – findById() chưa cài đặt)");
        return null;
    }

    /**
     * Mở rộng: tìm theo tên gần đúng (LIKE).
     *
     * TODO (DEMO Mở rộng – menu 6):
     *   sql = "SELECT id, name, salary FROM employee WHERE name LIKE ? ORDER BY id"
     *   ps.setString(1, "%" + keyword + "%");     // dấu % ghép vào GIÁ TRỊ, không ghép vào câu SQL
     *   Hỏi SV: viết "WHERE name LIKE '%" + keyword + "%'" thì sao? (SQL Injection)
     */
    public List<Employee> searchByName(String keyword) {
        List<Employee> list = new ArrayList<>();
        // TODO: LIKE ?
        System.out.println("(Mở rộng – searchByName() chưa cài đặt)");
        return list;
    }

    /**
     * Mở rộng: gọi Stored Procedure bằng CallableStatement (có tham số OUTPUT).
     * Cần chạy sql/Lab7_mo_rong.sql trước để tạo sp_employee_by_salary_range (MySQL: không có dbo.).
     *
     * TODO (DEMO Mở rộng – menu 7):
     *   String call = "{call sp_employee_by_salary_range(?, ?, ?)}";   // MySQL: không có dbo.
     *   try (Connection conn = DBConnect.getConnection();
     *        CallableStatement cs = conn.prepareCall(call)) {
     *       cs.setDouble(1, min); cs.setDouble(2, max);
     *       cs.registerOutParameter(3, Types.INTEGER);        // khai báo ? thứ 3 là OUT (p_total)
     *       try (ResultSet rs = cs.executeQuery()) { while (rs.next()) list.add(mapRow(rs)); }
     *       System.out.println("   (Stored procedure báo tìm thấy " + cs.getInt(3) + " nhân viên)");
     *   }
     *   Lưu ý: chỉ đọc được OUTPUT SAU KHI đã đọc hết ResultSet.
     */
    public List<Employee> findBySalaryRange(double min, double max) {
        List<Employee> list = new ArrayList<>();
        // TODO: CallableStatement
        System.out.println("(Mở rộng – findBySalaryRange() chưa cài đặt)");
        return list;
    }

    /**
     * Mở rộng: tăng lương cho nhiều nhân viên trong 1 TRANSACTION + BATCH.
     * Nếu 1 id không tồn tại -> rollback, không ai được tăng lương.
     *
     * TODO (DEMO Mở rộng – menu 8):
     *   sql = "UPDATE employee SET salary = salary * (1 + ? / 100.0) WHERE id = ?"
     *   try (Connection conn = DBConnect.getConnection()) {
     *       conn.setAutoCommit(false);                          // bắt đầu transaction
     *       try (PreparedStatement ps = conn.prepareStatement(sql)) {
     *           for (int id : ids) { ps.setDouble(1, percent); ps.setInt(2, id); ps.addBatch(); }   // gom, chưa gửi
     *           int[] results = ps.executeBatch();                // gửi 1 lần
     *           results[i] == 0 -> throw new SQLException("Không tồn tại nhân viên id = " + ids.get(i));
     *           conn.commit(); return true;                       // tất cả thành công -> lưu
     *       } catch (SQLException ex) {
     *           conn.rollback(); ...; return false;               // có lỗi -> hủy toàn bộ
     *       }
     *   }
     *   Demo: nhập "1,2" -> commit · nhập "1,99" -> rollback, xem lại danh sách: id 1 KHÔNG được tăng.
     *   Thử bỏ setAutoCommit(false) -> id 1 vẫn bị tăng dù id 99 lỗi: thấy ngay vì sao cần transaction.
     */
    public boolean raiseSalaries(List<Integer> ids, double percent) {
        // TODO: transaction + batch
        System.out.println("(Mở rộng – raiseSalaries() chưa cài đặt)");
        return false;
    }
}
