package service;

import model.Transaction;
import util.DBConnection;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransactionService {

    public void add(Transaction t) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO transactions(from_acc, to_acc, type, amount, time) VALUES(?, ?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, t.fromAcc);
                ps.setInt(2, t.toAcc);
                ps.setString(3, t.type);
                ps.setDouble(4, t.amount);
                ps.setTimestamp(5, Timestamp.valueOf(t.time));
                ps.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Transaction> getAll() {
        List<Transaction> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM transactions ORDER BY time DESC";
            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int fromAcc = rs.getInt("from_acc");
                    int toAcc = rs.getInt("to_acc");
                    String type = rs.getString("type");
                    double amount = rs.getDouble("amount");
                    LocalDateTime time = rs.getTimestamp("time").toLocalDateTime();
                    list.add(new Transaction(fromAcc, toAcc, type, amount, time));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}