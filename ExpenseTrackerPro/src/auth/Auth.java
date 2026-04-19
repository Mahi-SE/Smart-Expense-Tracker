package auth;

import db.DBConnection;
import java.sql.*;
import java.security.MessageDigest;
public class Auth {
	
	

	public static String hashPassword(String password) {
	    try {
	        MessageDigest md = MessageDigest.getInstance("SHA-256");
	        byte[] hash = md.digest(password.getBytes());

	        StringBuilder hex = new StringBuilder();
	        for (byte b : hash) {
	            hex.append(String.format("%02x", b));
	        }

	        return hex.toString();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}

	public static boolean login(String email, String pass) {
	    try {
	        Connection con = DBConnection.establishConnection();

	        PreparedStatement ps = con.prepareStatement(
	            "SELECT * FROM users WHERE email=? AND password=?"
	        );

	        ps.setString(1, email);
	        ps.setString(2, hashPassword(pass));

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            utils.Session.userId = rs.getInt("id");
	            utils.Session.userName =
	                rs.getString("first_name") + " " + rs.getString("last_name");

	            return true;
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return false;
	}
    public static void signup(String fn, String ln, String email, String pass) {
        try {
            Connection con = DBConnection.establishConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO users(first_name, last_name, email, password) VALUES(?,?,?,?)"
            );

            ps.setString(1, fn);
            ps.setString(2, ln);
            ps.setString(3, email);
            ps.setString(4, hashPassword(pass));

            ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}