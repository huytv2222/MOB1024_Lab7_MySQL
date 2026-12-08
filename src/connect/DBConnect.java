package connect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Kết nối tới CSDL lab06_jdbc trên MySQL (Lab 7 dùng chung database với Lab 6, đã làm xong ở Lab 6).
 *
 * >>> SỬA USER / PASSWORD cho đúng với MySQL trên máy bạn <<<
 *     - MySQL Installer / MySQL Workbench: user root, mật khẩu đặt lúc cài
 *     - XAMPP (MariaDB): user root, mật khẩu RỖNG -> PASSWORD = ""
 * (hoặc ghi đè khi chạy: -Ddb.user=... -Ddb.password=... -Ddb.url=...)
 */
public class DBConnect {

    //  jdbc:mysql://  localhost:3306  /lab06_jdbc  ?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Ho_Chi_Minh
    //  └ loại CSDL ┘  └ máy : cổng ┘  └ database ┘  └ bỏ SSL (môi trường học) ┘ └ cho phép đăng nhập MySQL 8 ┘ └ múi giờ ┘
    private static final String URL = System.getProperty("db.url",
            "jdbc:mysql://localhost:3306/lab06_jdbc"
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Ho_Chi_Minh");
    private static final String USER = System.getProperty("db.user", "root");
    private static final String PASSWORD = System.getProperty("db.password", "123456");

    public static Connection getConnection() throws SQLException {
        // Không cần Class.forName("com.mysql.cj.jdbc.Driver"): driver tự nạp khi có jar trong lib/
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /** Bài 1: chạy file này để kiểm tra kết nối. */
    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            System.out.println("Kết nối thành công tới database: " + conn.getCatalog());
            System.out.println("MySQL: " + conn.getMetaData().getDatabaseProductVersion());
        } catch (SQLException e) {
            System.out.println("Kết nối thất bại: " + e.getMessage());
        }
    }
}
