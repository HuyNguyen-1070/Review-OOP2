package qlsv;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        SinhVienDAO dao = new SinhVienDAO();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("4. Hiển thị tất cả");
            System.out.println("5. Tìm theo lớp");
            System.out.println("6. Tìm theo ngành");
            System.out.println("7. Sắp xếp theo GPA");
            System.out.println("8. Tìm theo tháng sinh");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.print("MSV: ");
                    String msv = sc.nextLine();

                    System.out.print("Họ tên: ");
                    String name = sc.nextLine();

                    System.out.print("Ngày sinh (yyyy-MM-dd): ");
                    String dob = sc.nextLine();

                    System.out.print("Ngành (CNTT/KTPM): ");
                    String major = sc.nextLine();

                    System.out.print("GPA: ");
                    double gpa = Double.parseDouble(sc.nextLine());

                    System.out.print("Lớp: ");
                    String lop = sc.nextLine();

                    SinhVien sv = new SinhVien(msv, name, dob, major, gpa, lop);

                    if (SVVerify.validate(sv)) {
                        dao.addSinhVien(sv);
                        System.out.println("✅ Thêm thành công!");
                    } else {
                        System.out.println("❌ Thêm thất bại do dữ liệu không hợp lệ!");
                    }
                }

                case 2 -> {
                    System.out.print("Nhập MSV cần sửa: ");
                    String msv = sc.nextLine();
                    System.out.print("Họ tên: ");
                    String name = sc.nextLine();
                    System.out.print("Ngày sinh (yyyy-MM-dd): ");
                    String dob = sc.nextLine();
                    System.out.print("Ngành (CNTT/KTPM): ");
                    String major = sc.nextLine();
                    System.out.print("GPA: ");
                    double gpa = Double.parseDouble(sc.nextLine());
                    System.out.print("Lớp: ");
                    String lop = sc.nextLine();

                    SinhVien sv = new SinhVien(msv, name, dob, major, gpa, lop);

                    if (SVVerify.validate(sv)) {
                        dao.updateSinhVien(sv);
                        System.out.println("✅ Cập nhật thành công!");
                    } else {
                        System.out.println("❌ Cập nhật thất bại do dữ liệu không hợp lệ!");
                    }
                }

                case 3 -> {
                    System.out.print("Nhập MSV cần xóa: ");
                    String msv = sc.nextLine();
                    if (dao.deleteSinhVien(msv)) {
                        System.out.println("✅ Đã xóa!");
                    } else {
                        System.out.println("❌ Không tìm thấy sinh viên để xóa!");
                    }
                }

                case 4 -> dao.getAll().forEach(System.out::println);

                case 5 -> {
                    System.out.print("Nhập lớp: ");
                    String lop = sc.nextLine();
                    dao.getByClass(lop).forEach(System.out::println);
                }

                case 6 -> {
                    System.out.print("Nhập ngành: ");
                    String major = sc.nextLine();
                    dao.getByMajor(major).forEach(System.out::println);
                }

                case 7 -> dao.getAllOrderByGpa().forEach(System.out::println);

                case 8 -> {
                    System.out.print("Nhập tháng: ");
                    int thang = Integer.parseInt(sc.nextLine());
                    dao.getByBirthMonth(thang).forEach(System.out::println);
                }
            }
        } while (choice != 0);

        sc.close();
    }
}
