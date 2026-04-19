package service;

import java.sql.*;
import javax.swing.table.DefaultTableModel;

import db.DBConnection;
import model.Expense;

public class ExpenseService {

    // ✅ ADD EXPENSE
    public static void addExpense(int userId, Expense e) {
        try {
            Connection con = DBConnection.establishConnection();

            String q = "INSERT INTO expenses(user_id,amount,category,date,note) VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setInt(1, userId);
            ps.setDouble(2, e.getAmount());
            ps.setString(3, e.getCategory());
            ps.setString(4, e.getDate());
            ps.setString(5, e.getNote());

            ps.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // ✅ LOAD EXPENSES (WITH ID + USER FILTER)
    public static void loadExpenses(DefaultTableModel model, int userId) {
        try {
            Connection con = DBConnection.establishConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT id, date, category, amount, note FROM expenses WHERE user_id=?"
            );

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"), // ✅ IMPORTANT
                    rs.getDate("date"),
                    rs.getString("category"),
                    rs.getDouble("amount"),
                    rs.getString("note")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ FILTER (USER SPECIFIC)
    public static void filter(DefaultTableModel model, String category, String month, int userId) {
        try {
            Connection con = DBConnection.establishConnection();

            String q = "SELECT id, date, category, amount, note FROM expenses " +
                       "WHERE user_id=? AND category LIKE ? AND date LIKE ?";

            PreparedStatement ps = con.prepareStatement(q);

            ps.setInt(1, userId);
            ps.setString(2, "%" + category + "%");
            ps.setString(3, month + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getDate("date"),
                    rs.getString("category"),
                    rs.getDouble("amount"),
                    rs.getString("note")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ TOTAL (USER SPECIFIC)
    public static double getTotal(int userId) {
        double total = 0;
        try {
            Connection con = DBConnection.establishConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT SUM(amount) as total FROM expenses WHERE user_id=?"
            );

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getDouble("total");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return total;
    }

    // ✅ DELETE
    public static void deleteExpense(int id) {
        try {
            Connection con = DBConnection.establishConnection();

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM expenses WHERE id=?"
            );

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ UPDATE
    public static void updateExpense(int id, String category, String note) {
        try {
            Connection con = DBConnection.establishConnection();

            PreparedStatement ps = con.prepareStatement(
                "UPDATE expenses SET category=?, note=? WHERE id=?"
            );

            ps.setString(1, category);
            ps.setString(2, note);
            ps.setInt(3, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ SET GOAL
    public static void setGoal(int userId, double goal) {
        try {
            Connection con = DBConnection.establishConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO goals(user_id, goal_amount) VALUES(?,?)"
            );

            ps.setInt(1, userId);
            ps.setDouble(2, goal);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ GET GOAL
    public static double getGoal(int userId) {
        double goal = 0;

        try {
            Connection con = DBConnection.establishConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT goal_amount FROM goals WHERE user_id=? ORDER BY id DESC LIMIT 1"
            );

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                goal = rs.getDouble("goal_amount");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return goal;
    }

    // ✅ ADVANCED FILTER (FIXED + USER SAFE)
    public static void advancedFilter(DefaultTableModel model,
                                      String keyword,
                                      String category,
                                      String from,
                                      String to,
                                      int userId) {
        try {
            Connection con = DBConnection.establishConnection();

            String query = "SELECT id, date, category, amount, note FROM expenses WHERE user_id=? ";
            
            if (!keyword.isEmpty()) {
                query += "AND note LIKE ? ";
            }
            if (!category.equals("All")) {
                query += "AND category=? ";
            }
            if (!from.isEmpty() && !to.isEmpty()) {
                query += "AND date BETWEEN ? AND ? ";
            }

            PreparedStatement ps = con.prepareStatement(query);

            int index = 1;
            ps.setInt(index++, userId);

            if (!keyword.isEmpty()) {
                ps.setString(index++, "%" + keyword + "%");
            }
            if (!category.equals("All")) {
                ps.setString(index++, category);
            }
            if (!from.isEmpty() && !to.isEmpty()) {
                ps.setString(index++, from);
                ps.setString(index++, to);
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("date"),
                    rs.getString("category"),
                    rs.getDouble("amount"),
                    rs.getString("note")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ SMART ANALYSIS (USER SPECIFIC)
    public static String getSmartAnalysis(int userId) {

        String result = "";

        try {
            Connection con = DBConnection.establishConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT category, SUM(amount) as total FROM expenses WHERE user_id=? GROUP BY category ORDER BY total DESC LIMIT 1"
            );
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                result += "⚠️ Highest spending: " + rs.getString("category") + "\n";
            }

            PreparedStatement ps2 = con.prepareStatement(
                "SELECT DATE_FORMAT(date,'%Y-%m') as m, SUM(amount) as t FROM expenses WHERE user_id=? GROUP BY m ORDER BY m DESC LIMIT 2"
            );
            ps2.setInt(1, userId);

            ResultSet rs2 = ps2.executeQuery();

            double last = 0, prev = 0;

            if (rs2.next()) last = rs2.getDouble("t");
            if (rs2.next()) prev = rs2.getDouble("t");

            if (last > prev) {
                result += "📈 Spending increased this month!";
            } else {
                result += "📉 Good! Spending decreased.";
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }
 // 🔍 Get latest goal with type
    public static ResultSet getLatestGoal(int userId) {
        try {
            Connection con = db.DBConnection.establishConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM goals WHERE user_id=? ORDER BY id DESC LIMIT 1"
            );

            ps.setInt(1, userId);
            return ps.executeQuery();

        } catch(Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // 🗑️ Delete goal
    public static void deleteGoal(int userId) {
        try {
            Connection con = db.DBConnection.establishConnection();

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM goals WHERE user_id=?"
            );

            ps.setInt(1, userId);
            ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // 📄 PDF for goal
    public static String getGoalReport(int userId) {

        double spent = getTotal(userId);
        double goal = getGoal(userId);

        return "User ID: " + userId +
               "\nSpent: ₹" + spent +
               "\nGoal: ₹" + goal +
               "\nRemaining: ₹" + (goal - spent);
    }
}