package qlsv;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class SVVerify {

    public static boolean checkMSVAndMajor(String msv, String major) {
        if (msv.matches("455105\\d{4}") && major.equals("CNTT")) {
            return true;
        } else if (msv.matches("455109\\d{4}") && major.equals("KTPM")) {
            return true;
        }
        return false;
    }

    public static String formatName(String name) {
        name = name.trim().toLowerCase();
        String[] parts = name.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String p : parts) {
            sb.append(Character.toUpperCase(p.charAt(0)))
              .append(p.substring(1)).append(" ");
        }
        return sb.toString().trim();
    }

    public static boolean checkDob(String dob) {
        try {
            LocalDate birth = LocalDate.parse(dob, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            int age = LocalDate.now().getYear() - birth.getYear();
            return age >= 15 && age <= 110;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static boolean checkGpa(double gpa) {
        return gpa >= 0.0 && gpa <= 10.0;
    }

    public static boolean validate(SinhVien sv) {
        if (!checkMSVAndMajor(sv.getMSV(), sv.getMajor())) {
            System.out.println("Lỗi: MSV không khớp với ngành.");
            return false;
        }
        if (!checkDob(sv.getDob())) {
            System.out.println("Lỗi: Ngày sinh không hợp lệ hoặc tuổi ngoài khoảng 15-110.");
            return false;
        }
        if (!checkGpa(sv.getGpa())) {
            System.out.println("Lỗi: GPA phải nằm trong [0.0, 10.0].");
            return false;
        }
        sv.setFullName(formatName(sv.getFullName()));
        return true;
    }
}
