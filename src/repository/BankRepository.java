package repository;

import model.*;
import util.DBConnection;

import java.sql.*;
import java.util.*;

public class BankRepository {

    // ➕ ADD ACCOUNT
    public void save(Account a) {
    	
        try {
            Connection con = DBConnection.getConnection();
            

            String sql = "INSERT INTO users(name, balance, type) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, a.getName());
            ps.setDouble(2, a.getBalance());
            ps.setString(3, a.getType());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔍 FIND ACCOUNT
    public Account find(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String type = rs.getString("type");

                return AccountFactory.create(
                    type,
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("balance")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // 📋 GET ALL
    public List<Account> getAll() {

        List<Account> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            ResultSet rs = con.createStatement()
                .executeQuery("SELECT * FROM users");

            while (rs.next()) {

                list.add(AccountFactory.create(
                    rs.getString("type"),
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("balance")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 🔄 UPDATE BALANCE
    public void update(Account a) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE users SET balance=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, a.getBalance());
            ps.setInt(2, a.getAccountNumber());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}