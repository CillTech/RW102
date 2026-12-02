package backend.repository.impl;

import backend.repository.IUserRepository;
import entity.Admin;
import entity.Employee;
import entity.Manager;
import entity.User_Role;
import entity.User;
import utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserRepositoryImpl implements IUserRepository {

    @Override
    public List<User> layTatCaUser() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM `user`";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String fullName = rs.getString("full_name");
                String email = rs.getString("email");
                String password = rs.getString("password");
                String role = rs.getString("role");

                if (role.equals("MANAGER")) {
                    int exp = rs.getInt("exp_in_year");
                    int pId = rs.getInt("project_id");
                    list.add(new Manager(id, fullName, email, password, exp, pId));
                } else if (role.equals("EMPLOYEE")) {
                    int pId = rs.getInt("project_id");
                    String skill = rs.getString("pro_skill");
                    list.add(new Employee(id, fullName, email, password, pId, skill));
                } else if (role.equals("ADMIN")) {
                    list.add(new Admin(id, fullName, email, password));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<User> layUserTheoProjectId(int projectId) {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM `user` WHERE `project_id` = ? AND `role` IN (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, projectId);
            pstmt.setString(2, User_Role.MANAGER.name());
            pstmt.setString(3, User_Role.EMPLOYEE.name());

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String fullName = rs.getString("full_name");
                    String email = rs.getString("email");
                    String password = rs.getString("password");
                    String strrole = rs.getString("role");
                    if (strrole.equals("MANAGER")) {
                        int exp = rs.getInt("exp_in_year");
                        int pId = rs.getInt("project_id");
                        list.add(new Manager(id, fullName, email, password, exp, pId));
                    } else if (strrole.equals("EMPLOYEE")) {
                        int pId = rs.getInt("project_id");
                        String skill = rs.getString("pro_skill");
                        list.add(new Employee(id, fullName, email, password, pId, skill));
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Admin loginAdmin(String email, String password) {
        String sql = "SELECT * FROM `user` WHERE `email` = ? AND `password` = ? AND `role` = ? LIMIT 1";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            pstmt.setString(2, password);
            pstmt.setString(3, User_Role.ADMIN.name());

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Admin(
                            rs.getInt("id"),
                            rs.getString("full_name"),
                            rs.getString("email"),
                            rs.getString("password")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean isEmailTonTai(String email) {
        String sql = "SELECT 1 FROM `user` WHERE `email` = ? LIMIT 1";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);

            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean taoEmployeeMoi(String fullName, String email) {
        String sql = "INSERT INTO `user` (`full_name`, `email`, `password`, `exp_in_year`, `pro_skill`, `project_id`, `role`) "
                + "VALUES (?, ?, '123456', NULL, NULL, NULL, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, fullName);
            pstmt.setString(2, email);
            pstmt.setString(3, User_Role.EMPLOYEE.name());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}