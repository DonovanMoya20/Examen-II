/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package auth.pck.ticosoft;

import database.pck.ticosoft.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.pck.ticosoft.User;
/**
 *
 * @author moyac
 */
public class UsersDAO {
    
    public User getAuthLogin(String email, String password) {
        try {
            Database db = new Database();
            Connection conn = db.getConnection();

            PreparedStatement pstat = conn.prepareStatement(
                "SELECT * FROM Users WHERE email = ? AND password = ?;"
            );
            pstat.setString(1, email);
            pstat.setString(2, password);

            ResultSet rs = pstat.executeQuery();

            while (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setLastName(rs.getString("last_name"));
                user.setEmail(rs.getString("email"));
                user.setType(rs.getString("type"));
                db.Close();
                return user;
            }

            db.Close();
            return null;
        } catch (SQLException ex) {
            System.getLogger(UsersDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return null;
        }
    }
}
