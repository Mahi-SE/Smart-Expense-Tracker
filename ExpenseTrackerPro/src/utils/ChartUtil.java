package utils;

import org.jfree.chart.*;
import org.jfree.chart.plot.PiePlot;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.data.category.DefaultCategoryDataset;

import java.awt.Color;
import java.awt.Desktop;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.DBConnection;

public class ChartUtil {

    // 🎯 PIE CHART (CATEGORY WISE - USER SPECIFIC)
    public static void showChart() {

        DefaultPieDataset data = new DefaultPieDataset();

        try {
            Connection con = DBConnection.establishConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT category, SUM(amount) as total FROM expenses WHERE user_id=? GROUP BY category"
            );

            ps.setInt(1, Session.userId); // ✅ USER SPECIFIC

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                data.setValue(
                    rs.getString("category"),
                    rs.getDouble("total")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        JFreeChart chart = ChartFactory.createPieChart(
                "Expense Distribution",
                data,
                true,
                true,
                false
        );

        // 🎨 COLORS
        PiePlot plot = (PiePlot) chart.getPlot();

        Color[] colors = {
            new Color(255,182,193),
            new Color(186,85,211),
            new Color(221,160,221),
            new Color(255,105,180),
            new Color(200,162,200)
        };

        int i = 0;
        for (Object key : data.getKeys()) {
            plot.setSectionPaint((Comparable) key, colors[i % colors.length]);
            i++;
        }

        plot.setBackgroundPaint(new Color(245,240,255));

        ChartFrame frame = new ChartFrame("Expense Chart", chart);
        frame.setSize(500, 500);
        frame.setVisible(true);
    }

    // 📊 MONTHLY BAR CHART (USER SPECIFIC)
    public static void showMonthlyChart(int userId, Color lineColor) {

        org.jfree.data.category.DefaultCategoryDataset dataset =
                new org.jfree.data.category.DefaultCategoryDataset();

        try {
            java.sql.Connection con = db.DBConnection.establishConnection();

            String query =
                "SELECT DATE_FORMAT(date,'%b') AS month, SUM(amount) AS total " +
                "FROM expenses WHERE user_id=? GROUP BY month ORDER BY MIN(date)";

            java.sql.PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);

            java.sql.ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                dataset.addValue(
                    rs.getDouble("total"),
                    "Expense",
                    rs.getString("month")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // 📈 LINE CHART
        org.jfree.chart.JFreeChart chart =
            org.jfree.chart.ChartFactory.createLineChart(
                "Monthly Expenses",
                "Month",
                "Amount",
                dataset
            );

        // 🎨 COLOR CUSTOMIZATION
        org.jfree.chart.plot.CategoryPlot plot = chart.getCategoryPlot();
        plot.setBackgroundPaint(new Color(245,240,255));

        org.jfree.chart.renderer.category.LineAndShapeRenderer renderer =
            new org.jfree.chart.renderer.category.LineAndShapeRenderer();

        renderer.setSeriesPaint(0, lineColor);
        renderer.setSeriesStroke(0, new java.awt.BasicStroke(3.0f));

        plot.setRenderer(renderer);

        // SHOW ON SCREEN
        org.jfree.chart.ChartFrame frame =
            new org.jfree.chart.ChartFrame("Monthly Chart", chart);

        frame.setSize(700,500);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    public static void exportChartToPDF(int userId, Color lineColor) {

        try {
            // Create dataset (same as above)
            org.jfree.data.category.DefaultCategoryDataset dataset =
                    new org.jfree.data.category.DefaultCategoryDataset();

            java.sql.Connection con = db.DBConnection.establishConnection();

            String query =
                "SELECT DATE_FORMAT(date,'%b') AS month, SUM(amount) AS total " +
                "FROM expenses WHERE user_id=? GROUP BY month ORDER BY MIN(date)";

            java.sql.PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);

            java.sql.ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                dataset.addValue(
                    rs.getDouble("total"),
                    "Expense",
                    rs.getString("month")
                );
            }

            // Create chart
            org.jfree.chart.JFreeChart chart =
                org.jfree.chart.ChartFactory.createLineChart(
                    "Monthly Expenses",
                    "Month",
                    "Amount",
                    dataset
                );

            // Convert chart to image
            java.io.File file = new java.io.File("MonthlyReport.pdf");

            com.itextpdf.text.Document document = new com.itextpdf.text.Document();
            com.itextpdf.text.pdf.PdfWriter.getInstance(document,
                    new java.io.FileOutputStream(file));

            document.open();

            java.awt.image.BufferedImage image =
                chart.createBufferedImage(600, 400);

            com.itextpdf.text.Image img =
                com.itextpdf.text.Image.getInstance(image, null);

            document.add(img);
            document.close();

            // 🚀 OPEN PDF AUTOMATICALLY
            Desktop.getDesktop().open(file);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}