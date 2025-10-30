package src.view;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;
import src.utils.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class TrendsPanel extends JPanel {
    public TrendsPanel() {
        setLayout(new BorderLayout());
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT value, timestamp FROM readings ORDER BY timestamp ASC";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                double value = rs.getDouble("value");
                String time = rs.getTimestamp("timestamp").toString();
                dataset.addValue(value, "Parameter", time.substring(11,16)); // display only time
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        JFreeChart chart = ChartFactory.createLineChart(
                "Readings Trend", "Time", "Value", dataset
        );
        ChartPanel chartPanel = new ChartPanel(chart);
        add(chartPanel, BorderLayout.CENTER);
    }
}
