package ui;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import service.ExpenseService;

public class GoalsUI extends JFrame {

    public GoalsUI(String username) {

        setTitle("Goals");
        setSize(1000,800);

        // 🌸 Background
        ImageIcon icon = new ImageIcon("src/images/bg2.jpg");
        Image img = icon.getImage();
        Image scaled = img.getScaledInstance(1000,800,Image.SCALE_SMOOTH);

        JLabel bg = new JLabel(new ImageIcon(scaled));
        bg.setLayout(new GridBagLayout());
        setContentPane(bg);

        // 💜 Panel
        JPanel panel = new JPanel(new GridLayout(8,2,10,10));
        panel.setBackground(new Color(255,240,250,200));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JTextField goalField = new JTextField();

        // 🎯 Goal Type
        String[] types = {"Monthly", "Total"};
        JComboBox<String> goalType = new JComboBox<>(types);

        JButton save = new JButton("Save Goal");
        JButton check = new JButton("Check Progress");
        JButton delete = new JButton("Delete Goal");
        JButton edit = new JButton("Edit Goal");
        JButton pdf = new JButton("Export PDF");
        JButton back = new JButton("Back");

        JProgressBar bar = new JProgressBar(0,100);

        // UI ADD
        panel.add(new JLabel("Goal Amount ₹"));
        panel.add(goalField);

        panel.add(new JLabel("Goal Type"));
        panel.add(goalType);

        panel.add(new JLabel("Progress"));
        panel.add(bar);

        panel.add(save);
        panel.add(check);

        panel.add(edit);
        panel.add(delete);

        panel.add(pdf);
        panel.add(back);

        bg.add(panel);

        // 🎯 SAVE
        save.addActionListener(e -> {
            try {
                double goal = Double.parseDouble(goalField.getText());
                String type = goalType.getSelectedItem().toString();

                ExpenseService.setGoal(utils.Session.userId, goal);

                JOptionPane.showMessageDialog(this, "Goal Saved (" + type + ")");

            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input!");
            }
        });

        // 📊 CHECK
        check.addActionListener(e -> {

            double spent = ExpenseService.getTotal(utils.Session.userId);
            double goal = ExpenseService.getGoal(utils.Session.userId);

            if(goal == 0){
                JOptionPane.showMessageDialog(this, "Set goal first!");
                return;
            }

            double percent = (spent / goal) * 100;

            bar.setValue((int) percent);
            bar.setStringPainted(true);
            bar.setForeground(new Color(186,85,211));

            JOptionPane.showMessageDialog(this,
                "Spent: ₹" + spent +
                "\nGoal: ₹" + goal +
                "\nUsed: " + percent + "%"
            );

            // 🔔 ALERT
            if(spent > goal) {
                JOptionPane.showMessageDialog(this, "⚠️ Goal Exceeded!");
            }
        });

        // ✏️ EDIT
        edit.addActionListener(e -> {
            try {
                ResultSet rs = ExpenseService.getLatestGoal(utils.Session.userId);

                if(rs != null && rs.next()) {
                    goalField.setText(rs.getString("goal_amount"));
                }

            } catch(Exception ex) {
                ex.printStackTrace();
            }
        });

        // 🗑️ DELETE
        delete.addActionListener(e -> {

            int confirm = JOptionPane.showConfirmDialog(this, "Delete goal?");

            if(confirm == JOptionPane.YES_OPTION) {
                ExpenseService.deleteGoal(utils.Session.userId);
                JOptionPane.showMessageDialog(this, "Goal Deleted!");
                goalField.setText("");
                bar.setValue(0);
            }
        });

        // 📄 PDF
        pdf.addActionListener(e -> {
            String report = ExpenseService.getGoalReport(utils.Session.userId);
            JOptionPane.showMessageDialog(this, report);
        });

        // 🔙 BACK
        back.addActionListener(e -> {
            new DashboardUI();
            dispose();
        });

        setVisible(true);
    }
}