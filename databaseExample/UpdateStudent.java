package com.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateStudent {

    public static void main(String[] args) {

        String sql = "UPDATE student SET course = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "Spring Boot");
            ps.setInt(2, 2);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Student Updated successfully");
            } else {
                System.out.println("Student ID not found");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}