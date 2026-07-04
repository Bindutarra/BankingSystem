package dao;

import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserDAO {

    public void addUser(String name) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO users(name, balance) VALUES(?, 0)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, name);
        ps.executeUpdate();
    }
}