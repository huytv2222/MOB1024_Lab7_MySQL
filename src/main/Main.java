package main;

import entity.Employee;
import repository.EmployeeRepository;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final EmployeeRepository repo = new EmployeeRepository();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n========= QUẢN LÝ NHÂN VIÊN (JDBC) =========");
            System.out.println("1. Xem danh sách");
            System.out.println("2. Thêm nhân viên");
            System.out.println("3. Cập nhật nhân viên theo id");
            System.out.println("4. Xóa nhân viên theo id");
            System.out.println("5. Tìm nhân viên theo mã (Bài 4)");
            System.out.println("6. Tìm theo tên (mở rộng)");
            System.out.println("7. Tìm theo khoảng lương - Stored Procedure (mở rộng)");
            System.out.println("8. Tăng lương nhiều người - Transaction (mở rộng)");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            String c = sc.nextLine().trim();
            try {
                switch (c) {
                    case "1" -> showAll();
                    case "2" -> add();
                    case "3" -> update();
                    case "4" -> delete();
                    case "5" -> findById();
                    case "6" -> print(repo.searchByName(ask("Từ khóa tên: ")));
                    case "7" -> print(repo.findBySalaryRange(askDouble("Lương từ: "), askDouble("Lương đến: ")));
                    case "8" -> raise();
                    case "0" -> {
                        System.out.println("Tạm biệt!");
                        return;
                    }
                    default -> System.out.println("Lựa chọn không hợp lệ");
                }
            } catch (NumberFormatException e) {
                System.out.println("=> Dữ liệu số không hợp lệ!");
            }
        }
    }

    private static void showAll() {
        print(repo.getAll());
    }

    private static void add() {
        String name = ask("Tên: ");
        double salary = askDouble("Lương: ");
        if (name.isEmpty() || salary < 0) {
            System.out.println("=> Tên không được rỗng và lương phải >= 0");
            return;
        }
        int id = repo.insert(new Employee(name, salary));
        System.out.println(id > 0 ? "=> Thêm thành công, id mới = " + id : "=> Thêm thất bại");
        showAll();
    }

    private static void update() {
        int id = askInt("Id cần sửa: ");
        Employee e = repo.findById(id);
        if (e == null) {
            System.out.println("=> Không tồn tại nhân viên id = " + id);
            return;
        }
        System.out.println("Hiện tại: " + e);
        String name = ask("Tên mới (Enter để giữ nguyên): ");
        String salary = ask("Lương mới (Enter để giữ nguyên): ");
        if (!name.isEmpty()) e.setName(name);
        if (!salary.isEmpty()) e.setSalary(Double.parseDouble(salary));
        System.out.println(repo.update(e) ? "=> Cập nhật thành công" : "=> Cập nhật thất bại");
        showAll();
    }

    private static void delete() {
        int id = askInt("Id cần xóa: ");
        System.out.println(repo.delete(id) ? "=> Xóa thành công" : "=> Không có nhân viên id = " + id);
        showAll();
    }

    private static void findById() {
        int id = askInt("Nhập mã nhân viên: ");
        Employee e = repo.findById(id);
        if (e != null) {
            System.out.println("=> Tìm kiếm THÀNH CÔNG:");
            System.out.println("   " + e);
        } else {
            System.out.println("=> Tìm kiếm THẤT BẠI: không có nhân viên mã " + id);
        }
    }

    private static void raise() {
        String[] parts = ask("Danh sách id (cách nhau dấu phẩy): ").split(",");
        List<Integer> ids = Arrays.stream(parts).map(String::trim).map(Integer::parseInt).toList();
        double percent = askDouble("Tăng bao nhiêu %: ");
        System.out.println(repo.raiseSalaries(ids, percent) ? "=> Đã tăng lương (commit)" : "=> Không thay đổi gì (rollback)");
        showAll();
    }

    private static void print(List<Employee> list) {
        if (list.isEmpty()) {
            System.out.println("(Không có dữ liệu)");
            return;
        }
        System.out.println("ID   | Tên                    |          Lương");
        list.forEach(System.out::println);
    }

    private static String ask(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    private static int askInt(String msg) {
        return Integer.parseInt(ask(msg));
    }

    private static double askDouble(String msg) {
        return Double.parseDouble(ask(msg));
    }
}
