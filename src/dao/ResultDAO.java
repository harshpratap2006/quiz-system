package dao;

import model.Result;
import java.sql.*;
import java.util.*;

public class ResultDAO {

    public void saveResult(Result r) {
        String sql = "INSERT INTO Results(user_id, quiz_id, score) VALUES(?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, r.getUserId());
            ps.setInt(2, r.getQuizId());
            ps.setInt(3, r.getScore());
            ps.executeUpdate();

        } catch (Exception e) {
            throw new AppException("Failed to save result: " + e.getMessage(), e);
        }
    }

    public List<Result> getUserResults(int userId) {
        List<Result> list = new ArrayList<>();
        String sql = "SELECT * FROM Results WHERE user_id=? ORDER BY date DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Result(
                        rs.getInt("result_id"),
                        userId,
                        rs.getInt("quiz_id"),
                        rs.getInt("score"),
                        rs.getTimestamp("date")
                ));
            }

        } catch (Exception e) {
            throw new AppException("Failed to load results: " + e.getMessage(), e);
        }

        return list;
    }
}