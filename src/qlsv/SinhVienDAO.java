package qlsv;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SinhVienDAO {
    public boolean addSinhVien(SinhVien sv) {
        String sql = "INSERT INTO sinhvien(MSV, fullName, dob, major, gpa, className) VALUES(?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sv.getMSV());
            ps.setString(2, sv.getFullName());
            ps.setString(3, sv.getDob());
            ps.setString(4, sv.getMajor());
            ps.setDouble(5, sv.getGpa());
            ps.setString(6, sv.getClassName());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<SinhVien> getAll() {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM sinhvien";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new SinhVien(
                        rs.getString("MSV"),
                        rs.getString("fullName"),
                        rs.getString("dob"),
                        rs.getString("major"),
                        rs.getDouble("gpa"),
                        rs.getString("className")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean deleteSinhVien(String msv) {
        String sql = "DELETE FROM sinhvien WHERE MSV=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, msv);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateSinhVien(SinhVien sv) {
        String sql = "UPDATE sinhvien SET fullName=?, dob=?, major=?, gpa=?, className=? WHERE MSV=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sv.getFullName());
            ps.setString(2, sv.getDob());
            ps.setString(3, sv.getMajor());
            ps.setDouble(4, sv.getGpa());
            ps.setString(5, sv.getClassName());
            ps.setString(6, sv.getMSV());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<SinhVien> getByClass(String className) {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM sinhvien WHERE className=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, className);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new SinhVien(
                        rs.getString("MSV"),
                        rs.getString("fullName"),
                        rs.getString("dob"),
                        rs.getString("major"),
                        rs.getDouble("gpa"),
                        rs.getString("className")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<SinhVien> getByMajor(String major) {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM sinhvien WHERE major=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, major);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new SinhVien(
                        rs.getString("MSV"),
                        rs.getString("fullName"),
                        rs.getString("dob"),
                        rs.getString("major"),
                        rs.getDouble("gpa"),
                        rs.getString("className")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<SinhVien> getAllOrderByGpa() {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM sinhvien ORDER BY gpa DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new SinhVien(
                        rs.getString("MSV"),
                        rs.getString("fullName"),
                        rs.getString("dob"),
                        rs.getString("major"),
                        rs.getDouble("gpa"),
                        rs.getString("className")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<SinhVien> getByBirthMonth(int month) {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM sinhvien WHERE MONTH(STR_TO_DATE(dob, '%Y-%m-%d'))=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, month);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new SinhVien(
                        rs.getString("MSV"),
                        rs.getString("fullName"),
                        rs.getString("dob"),
                        rs.getString("major"),
                        rs.getDouble("gpa"),
                        rs.getString("className")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
