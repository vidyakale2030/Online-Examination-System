package dao;

import database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public int login(String username, String password) {

        String sql = "SELECT id FROM users WHERE username=? AND password=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("id");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }

    public boolean updateProfile(
            int userId,
            String displayName,
            String newPassword) {

        String sql;

        if (newPassword.isEmpty()) {
            sql = "UPDATE users SET display_name=? WHERE id=?";
        } else {
            sql = "UPDATE users SET display_name=?, password=? WHERE id=?";
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, displayName);

            if (newPassword.isEmpty()) {
                ps.setInt(2, userId);
            } else {
                ps.setString(2, newPassword);
                ps.setInt(3, userId);
            }

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public String getDisplayName(int userId) {

        String sql = "SELECT display_name FROM users WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getString("display_name");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
