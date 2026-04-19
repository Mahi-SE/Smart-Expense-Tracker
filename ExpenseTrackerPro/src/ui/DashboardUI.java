package ui;
import java.awt.*;
import javax.swing.*;
import java.awt.Color;
import javax.swing.table.DefaultTableModel;

import model.Expense;
import service.ExpenseService;
import utils.*;

import com.toedter.calendar.JDateChooser;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;

public class DashboardUI extends JFrame {
	
	private static final long serialVersionUID = 1L;

    DefaultTableModel model;

    public DashboardUI() {
    	Color bg = new Color(245,240,255);
    	Color panelColor = new Color(230,220,250);
    	Color buttonColor = new Color(255,182,193);
    	Color textColor = new Color(70,50,100);

        setTitle("Dashboard");
        setSize(1000,800);

     // 🌸 Background Image
     ImageIcon icon = new ImageIcon(getClass().getResource("/images/bg2.jpg"));
     Image img = icon.getImage();
     Image scaledImg = img.getScaledInstance(
    		    getWidth(),
    		    getHeight(),
    		    Image.SCALE_SMOOTH
    		);
     JLabel background = new JLabel(new ImageIcon(scaledImg));
     background.setLayout(new BorderLayout());

     setContentPane(background);
        getContentPane().setBackground(bg);

        model = new DefaultTableModel(new String[]{"ID","Date","Category","Amount","Note"},0);
        JTable table = new JTable(model);
        table.setRowHeight(25);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        table.setBackground(Color.WHITE);
        table.setForeground(new Color(70,50,100));

        table.getTableHeader().setBackground(new Color(230,220,250));
        table.getTableHeader().setForeground(new Color(70,50,100));
        table.setBackground(Color.WHITE);
        table.setForeground(textColor);
        table.setRowHeight(25);

        table.getTableHeader().setBackground(panelColor);
        table.getTableHeader().setForeground(textColor);
        
        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);
        table.getColumnModel().getColumn(0).setWidth(0);

        JScrollPane scroll = new JScrollPane(table);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(new Color(255, 255, 255, 180));

        tablePanel.add(scroll);

        add(tablePanel, BorderLayout.CENTER);
        JPanel top = new JPanel();
        top.setLayout(new FlowLayout());
        top.setBackground(new Color(255, 240, 250, 200)); // glass pink
      
  

        JPanel bottom = new JPanel();
        bottom.setBackground(new Color(255, 240, 250, 200));

        JButton add = new JButton("Add");
        JButton total = new JButton("Total");
        JButton pdf = new JButton("PDF");
        JButton graph = new JButton("Graph");
        JButton monthlyGraph = new JButton("Monthly Graph");
        JButton delete = new JButton("Delete");
        JButton edit = new JButton("Edit");
        JButton logout = new JButton("Logout");
        JButton goalsBtn = new JButton("Goals");
        JButton ai = new JButton("AI Suggestion");
        JButton exportPDF = new JButton("Export Report");
        

        bottom.add(add);
        bottom.add(total);
        bottom.add(pdf);
        bottom.add(graph);
        bottom.add(monthlyGraph);
        bottom.add(delete);
        bottom.add(edit);
        bottom.add(goalsBtn);
        bottom.add(ai);
        bottom.add(logout);
        bottom.add(exportPDF);
        
        add.setBackground(buttonColor);
        total.setBackground(buttonColor);
        pdf.setBackground(buttonColor);
        graph.setBackground(buttonColor);
        delete.setBackground(buttonColor);
        edit.setBackground(buttonColor);
        logout.setBackground(buttonColor);
        monthlyGraph.setBackground(buttonColor);
       

        add.setForeground(textColor);
        total.setForeground(textColor);
        pdf.setForeground(textColor);
        graph.setForeground(textColor);
        delete.setForeground(textColor);
        edit.setForeground(textColor);
        logout.setForeground(textColor);
        
        monthlyGraph.setForeground(textColor);
        

        add.setFocusPainted(false);
        total.setFocusPainted(false);
        pdf.setFocusPainted(false);
        graph.setFocusPainted(false);
        delete.setFocusPainted(false);
        edit.setFocusPainted(false);
        logout.setFocusPainted(false);
       
        monthlyGraph.setFocusPainted(false);
        
        goalsBtn.setBackground(buttonColor);
        goalsBtn.setForeground(textColor);
        goalsBtn.setFocusPainted(false);
        

        add(bottom, java.awt.BorderLayout.SOUTH);
        
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(panelColor);

        // LEFT: Title
        JLabel title = new JLabel("💸 Smart Expense Tracker");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(textColor);

        // RIGHT: User
        JLabel userLabel = new JLabel("Welcome " + Session.userName + " 👋");
        userLabel.setForeground(textColor);

        // CENTER: FILTER PANEL
        JPanel filterPanel = new JPanel();
        filterPanel.setBackground(new Color(255, 240, 250, 200));

        // 🎯 Category dropdown
        String[] categories = {"All", "Food", "Travel", "Shopping", "Bills", "Other"};
        JComboBox<String> categoryBox = new JComboBox<>(categories);

        // 📅 Date pickers
        JDateChooser fromDate = new JDateChooser();
        JDateChooser toDate = new JDateChooser();

        // 🔍 Live search field
        JTextField searchField = new JTextField(10);

        filterPanel.add(new JLabel("Category"));
        filterPanel.add(categoryBox);

        filterPanel.add(new JLabel("From"));
        filterPanel.add(fromDate);

        filterPanel.add(new JLabel("To"));
        filterPanel.add(toDate);

        filterPanel.add(new JLabel("Search"));
        filterPanel.add(searchField);

        // ADD ALL
        topBar.add(title, BorderLayout.WEST);
        topBar.add(filterPanel, BorderLayout.CENTER);
        topBar.add(userLabel, BorderLayout.EAST);

        add(topBar, BorderLayout.NORTH);
        // Load data
        ExpenseService.loadExpenses(model, utils.Session.userId);
        // Actions
   

        add.addActionListener(e -> {

            JTextField amount = new JTextField();
            JTextField categoryField = new JTextField();
            JTextField note = new JTextField();

            // 📅 Date Picker
            com.toedter.calendar.JDateChooser dateChooser = new com.toedter.calendar.JDateChooser();

            Object[] fields = {
                "Amount:", amount,
                "Category:", categoryField,
                "Date:", dateChooser,
                "Note:", note
            };

            int option = JOptionPane.showConfirmDialog(
                this,
                fields,
                "Add Expense",
                JOptionPane.OK_CANCEL_OPTION
            );

            if (option == JOptionPane.OK_OPTION) {
                try {

                    if (dateChooser.getDate() == null) {
                        JOptionPane.showMessageDialog(this, "Select date!");
                        return;
                    }

                    // Get date from picker
                	java.util.Date selectedDate = dateChooser.getDate();

                	java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");

                	String date = sdf.format(selectedDate);
                	
                    // Save to DB
                	ExpenseService.addExpense(
                		    utils.Session.userId,
                        new model.Expense(
                            Double.parseDouble(amount.getText()),
                            categoryField.getText(),
                            date,
                            note.getText()
                        )
                    );

                    // Refresh table
                    model.setRowCount(0);
                    ExpenseService.loadExpenses(model, utils.Session.userId);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Invalid Input!");
                }
            }
        });

        total.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Total: ₹" + ExpenseService.getTotal(utils.Session.userId));
        });

        pdf.addActionListener(e -> {
        	PDFGenerator.generate(ExpenseService.getTotal(utils.Session.userId));
        });

        graph.addActionListener(e -> {
            ChartUtil.showChart();
        });
        
        delete.addActionListener(e -> {

            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Select a row first!");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this, "Delete this expense?");

            if (confirm == JOptionPane.YES_OPTION) {

                int id = Integer.parseInt(model.getValueAt(selectedRow, 0).toString());

                ExpenseService.deleteExpense(id);

                model.setRowCount(0);
                ExpenseService.loadExpenses(model, utils.Session.userId);
            }
        });
        edit.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select row!");
                return;
            }

            String oldCategory = model.getValueAt(row, 2).toString();
            String oldNote = model.getValueAt(row, 4).toString();

            JTextField categorynew = new JTextField(oldCategory);
            JTextField note = new JTextField(oldNote);

            Object[] fields = {
                "Category:", categorynew,
                "Note:", note
            };

            int option = JOptionPane.showConfirmDialog(this, fields);

            if (option == JOptionPane.OK_OPTION) {

                int id = Integer.parseInt(model.getValueAt(row, 0).toString());

                ExpenseService.updateExpense(id, categorynew.getText(), note.getText());

                model.setRowCount(0);
                ExpenseService.loadExpenses(model, utils.Session.userId);
            }
        });
        
        logout.addActionListener(e -> {
            new LoginUI();
            dispose(); // close 
        });
        
        goalsBtn.addActionListener(e -> {
        	new GoalsUI(utils.Session.userName);
            dispose();
        });
        
        searchField.getDocument().addDocumentListener(new DocumentListener() {

            public void insertUpdate(DocumentEvent e) {
                filterNow();
            }

            public void removeUpdate(DocumentEvent e) {
                filterNow();
            }

            public void changedUpdate(DocumentEvent e) {
                filterNow();
            }

            private void filterNow() {
                model.setRowCount(0);

                String keyword = searchField.getText();
                String category = categoryBox.getSelectedItem().toString();

                String from = "", to = "";

                try {
                    if (fromDate.getDate() != null) {
                        from = new java.text.SimpleDateFormat("yyyy-MM-dd").format(fromDate.getDate());
                    }
                    if (toDate.getDate() != null) {
                        to = new java.text.SimpleDateFormat("yyyy-MM-dd").format(toDate.getDate());
                    }
                } catch(Exception ex) {}

                ExpenseService.advancedFilter(model, keyword, category, from, to, utils.Session.userId);
            }
        });
        ai.addActionListener(e -> {
            String msg = ExpenseService.getSmartAnalysis(utils.Session.userId);
            JOptionPane.showMessageDialog(this, msg);
        });
        monthlyGraph.addActionListener(e -> {

            Color selectedColor = JColorChooser.showDialog(
                this,
                "Pick Graph Color",
                Color.PINK
            );

            if (selectedColor != null) {
                ChartUtil.showMonthlyChart(utils.Session.userId, selectedColor);
            }
        });
        exportPDF.addActionListener(e -> {

            Color selectedColor = JColorChooser.showDialog(
                this,
                "Pick Graph Color",
                Color.PINK
            );

            if (selectedColor != null) {
                ChartUtil.exportChartToPDF(utils.Session.userId, selectedColor);
            }
        });
        setVisible(true);
    }
}