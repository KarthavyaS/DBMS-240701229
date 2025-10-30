package src.view;

import src.controller.HabitatController;
import src.model.Habitat;
import src.utils.DBConnection;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.*;
import java.util.List;

public class HabitatQualityUI extends JFrame {
    private JTabbedPane tabPane;

    // THEME COLORS
    private final Color DARK_GREEN = new Color(34, 87, 44);
    private final Color BASE_GREEN = new Color(55, 155, 75);
    private final Color LIGHT_GREEN = new Color(210, 235, 190);
    private final Color SUPER_LIGHT_GREEN = new Color(235, 255, 230);
    private final Color ACCENT_YELLOW = new Color(255, 236, 179);
    private final Color CONTRAST_ORANGE = new Color(215, 120, 30); // For alerts
    private final Color HEADLINE_GREEN = new Color(30, 90, 40);
    private final Color CONTRAST_WHITE = Color.WHITE;

    public HabitatQualityUI() {
    setTitle("Habitat Health Tracker");
    setSize(1050, 700);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setLocationRelativeTo(null);

    // Set the background panel as the window background
    // Use your actual filename and path

    JSplitPane splitPane = new JSplitPane();
    splitPane.setDividerLocation(200);

    splitPane.setLeftComponent(createSidebar());
    tabPane = createTabPane();
    splitPane.setRightComponent(tabPane);

    // Add the split pane to the background panel (now the main content pane)
    getContentPane().add(splitPane);

    setVisible(true);
}


    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(9, 1, 10, 10));
        sidebar.setBackground(DARK_GREEN);

        String[] buttons = {
            "Habitats", "Trends", "Alerts", "Add Data", "Settings", "Help",
            "Parameters Table", "Readings Table", "Risk Levels Table"
        };

        for (int i = 0; i < buttons.length; i++) {
            JButton btn = new JButton(buttons[i]);
            btn.setFocusPainted(false);
            btn.setForeground(CONTRAST_WHITE);
            btn.setBackground(BASE_GREEN);
            btn.setFont(new Font("Arial", Font.BOLD, 15));
            btn.setBorder(new EmptyBorder(10, 20, 10, 20));

            final int tabIndex = i;
            btn.addActionListener(e -> tabPane.setSelectedIndex(tabIndex));
            sidebar.add(btn);
        }
        return sidebar;
    }

    private JTabbedPane createTabPane() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Habitats", createHabitatsPanel());
        tabs.addTab("Trends", createTrendsPanel());
        tabs.addTab("Alerts", createAlertsPanel());
        tabs.addTab("Add Data", createAddDataPanel());
        tabs.addTab("Settings", createSettingsPanel());
        tabs.addTab("Help", createHelpPanel());
        tabs.addTab("Parameters Table", createTablePanel("parameters"));
        tabs.addTab("Readings Table", createTablePanel("readings"));
        tabs.addTab("Risk Levels Table", createTablePanel("risklevels"));
        return tabs;
    }

    private JPanel createHabitatsPanel() {
        BackgroundPanel panel=new BackgroundPanel("C:\\Users\\Karthavya S\\Desktop\\Habitat Assesment Tracker Db project1\\src\\images\\project_bg.png");
        panel.setOpaque(false);
        panel.setBackground(SUPER_LIGHT_GREEN);

        HabitatController hc = new HabitatController();
        List<Habitat> habitats = hc.getHabitats();

        String[] columnNames = {"Name", "Location", "Description"};
        Object[][] data = new Object[habitats.size()][3];
        for (int i = 0; i < habitats.size(); i++) {
            data[i][0] = habitats.get(i).getName();
            data[i][1] = habitats.get(i).getLocation();
            data[i][2] = habitats.get(i).getDescription();
        }

        JTable table = new JTable(data, columnNames);
        table.setRowHeight(18);
        table.setFont(new Font("Serif", Font.PLAIN, 16));
        table.setForeground(DARK_GREEN);
        table.setBackground(CONTRAST_WHITE);
        table.setSelectionBackground(BASE_GREEN);
        table.setSelectionForeground(CONTRAST_WHITE);
        JScrollPane scrollPane = new JScrollPane(table);

        JLabel title = new JLabel("Available Habitats");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(HEADLINE_GREEN);

        panel.add(title, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel alertPanel = new JPanel();
        alertPanel.setBackground(ACCENT_YELLOW);
        JLabel alertText = new JLabel("⚠️  2 habitats need urgent attention!");
        alertText.setFont(new Font("Arial", Font.BOLD, 17));
        alertText.setForeground(CONTRAST_ORANGE);
        alertPanel.add(alertText);
        panel.add(alertPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createTrendsPanel() {
        BackgroundPanel panel=new BackgroundPanel("C:\\Users\\Karthavya S\\Desktop\\Habitat Assesment Tracker Db project1\\src\\images\\project_bg.png");
        panel.setLayout(new BorderLayout());
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT value, timestamp FROM readings ORDER BY timestamp ASC";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                double value = rs.getDouble("value");
                String time = rs.getTimestamp("timestamp").toString();
                dataset.addValue(value, "Temperature", time.substring(11, 16)); // show hour:min
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JFreeChart chart = ChartFactory.createLineChart(
            "Temperature Readings Trend",
            "Time",
            "Value",
            dataset
        );
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(680, 350));
        panel.add(chartPanel, BorderLayout.CENTER);

        JLabel header = new JLabel("Habitat Trends (Live DB Data)", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 20));
        header.setForeground(DARK_GREEN);
        panel.add(header, BorderLayout.NORTH);

        return panel;
    }

    private JPanel createAlertsPanel() {
    BackgroundPanel panel = new BackgroundPanel("C:\\Users\\Karthavya S\\Desktop\\Habitat Assesment Tracker Db project1\\src\\images\\project_bg.png");
    panel.setLayout(new BorderLayout());
    JLabel alertsLabel = new JLabel("Current Alerts", SwingConstants.CENTER);
    alertsLabel.setFont(new Font("Arial", Font.BOLD, 20));
    alertsLabel.setForeground(DARK_GREEN); 

    JTextArea alertArea = new JTextArea();
    alertArea.setFont(new Font("Arial", Font.PLAIN, 16));
    alertArea.setBackground(new Color(255,236,179,180)); // translucent yellow
    alertArea.setEditable(false);
    alertArea.setText(getAlertsText());
    panel.add(alertsLabel, BorderLayout.NORTH);
    panel.add(alertArea, BorderLayout.CENTER);
    return panel;
}


    private String getAlertsText() {
        StringBuilder sb = new StringBuilder();
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT h.name AS habitat_name, p.name AS parameter_name, r.value, r.timestamp " +
                         "FROM readings r " +
                         "JOIN habitats h ON r.habitat_id = h.habitat_id " +
                         "JOIN parameters p ON r.parameter_id = p.parameter_id " +
                         "WHERE r.value > ? " +
                         "ORDER BY r.timestamp DESC";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDouble(1, 28.0); // threshold
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                sb.append("ALERT: ")
                  .append(rs.getString("parameter_name"))
                  .append(" high (")
                  .append(rs.getDouble("value"))
                  .append(") in habitat '")
                  .append(rs.getString("habitat_name"))
                  .append("' at ")
                  .append(rs.getTimestamp("timestamp").toString())
                  .append("\n");
            }

            if (sb.length() == 0) sb.append("No current alerts.");

        } catch (SQLException e) {
            sb.append("Error fetching alerts.");
            e.printStackTrace();
        }
        return sb.toString();
    }

    private JPanel createAddDataPanel() {
        JPanel panel=new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BorderLayout());
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(SUPER_LIGHT_GREEN);
        JTextField nameField = new JTextField(15);
        JTextField locField = new JTextField(15);
        JTextArea descArea = new JTextArea(3, 15);
        JButton addBtn = new JButton("Add Habitat");
        JLabel statusLabel = new JLabel(" ");

        panel.add(new JLabel("Habitat Name:")); panel.add(nameField);
        panel.add(new JLabel("Location:")); panel.add(locField);
        panel.add(new JLabel("Description:")); panel.add(descArea);
        panel.add(Box.createVerticalStrut(12));
        panel.add(addBtn);
        panel.add(statusLabel);

        addBtn.setBackground(BASE_GREEN);
        addBtn.setForeground(CONTRAST_WHITE);

        addBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String loc = locField.getText().trim();
            String desc = descArea.getText().trim();
            if (!name.isEmpty() && !loc.isEmpty()) {
                boolean ok = new HabitatController().addHabitat(name, loc, desc);
                statusLabel.setText(ok ? "Habitat added." : "Error adding habitat.");
                tabPane.setComponentAt(0, createHabitatsPanel());
            } else {
                statusLabel.setText("Please fill in all fields.");
            }
        });
        return panel;
    }

    private JPanel createSettingsPanel() {
        BackgroundPanel panel=new BackgroundPanel("C:\\Users\\Karthavya S\\Desktop\\Habitat Assesment Tracker Db project1\\src\\images\\project_bg.png");       
        panel.setLayout(new BorderLayout());

        JLabel settingsLabel = new JLabel("Settings", SwingConstants.CENTER);
        settingsLabel.setFont(new Font("Arial", Font.BOLD, 20));
        settingsLabel.setForeground(DARK_GREEN);
        panel.add(settingsLabel, BorderLayout.NORTH);

        JTextArea settingsArea = new JTextArea(
            "Adjust application settings:\n" +
            "- Database host: localhost\n" +
            "- Database: habitat_tracker\n" +
            "- Alert threshold: 28°C\n" +
            "(More settings can be added as needed.)"
        );
        settingsArea.setFont(new Font("Arial", Font.PLAIN, 16));
        settingsArea.setEditable(false);
        settingsArea.setBackground(new Color(235,255,230,180));
        panel.add(settingsArea, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createHelpPanel() {
    BackgroundPanel panel = new BackgroundPanel("/images/project_bg.png");
    panel.setLayout(new BorderLayout());
    JLabel helpLabel = new JLabel("Help & Info", SwingConstants.CENTER);
    helpLabel.setFont(new Font("Arial", Font.BOLD, 20));
    helpLabel.setForeground(DARK_GREEN);

    JTextArea helpArea = new JTextArea(
        "Habitat Quality Assessment Tracker Help:\n\n" +
        "- Habitats: View a list of managed habitats in the database.\n" +
        "- Trends: See live temperature data trends over time from readings table.\n" +
        "- Alerts: All current alerts are listed, based on parameter values.\n" +
        "- Add Data: Add new habitats. All fields are required.\n" +
        "- Settings: Review main system options and thresholds.\n" +
        "For more support, contact: admin@email.com"
    );
    helpArea.setFont(new Font("Arial", Font.PLAIN, 16));
    helpArea.setEditable(false);
    helpArea.setBackground(new Color(235,255,230,180)); // translucent light green
    panel.add(helpLabel, BorderLayout.NORTH);
    panel.add(helpArea, BorderLayout.CENTER);
    return panel;
}

    // Table display — green rows, headline highlighting
    private JPanel createTablePanel(String tableName) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(SUPER_LIGHT_GREEN);

        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement(
            ResultSet.TYPE_SCROLL_INSENSITIVE,
            ResultSet.CONCUR_READ_ONLY
            );
            ResultSet rs = stmt.executeQuery("SELECT * FROM " + tableName);


            ResultSetMetaData meta = rs.getMetaData();
            int columnCount = meta.getColumnCount();

            String[] columnNames = new String[columnCount];
            for (int i = 1; i <= columnCount; i++) {
                columnNames[i - 1] = meta.getColumnName(i);
            }

            rs.last();
            int rowCount = rs.getRow();
            rs.beforeFirst();
            Object[][] data = new Object[rowCount][columnCount];
            int row = 0;
            while (rs.next()) {
                for (int col = 0; col < columnCount; col++) {
                    data[row][col] = rs.getObject(col + 1);
                }
                row++;
            }

            JTable table = new JTable(data, columnNames);
            table.setRowHeight(18);
            table.setFont(new Font("Arial", Font.PLAIN, 15));
            table.setForeground(BASE_GREEN);
            table.setBackground(CONTRAST_WHITE);
            table.setSelectionBackground(DARK_GREEN);
            table.setSelectionForeground(CONTRAST_WHITE);
            JScrollPane scrollPane = new JScrollPane(table);

            JLabel title = new JLabel("Table: " + tableName, SwingConstants.CENTER);
            title.setFont(new Font("Arial", Font.BOLD, 20));
            title.setForeground(DARK_GREEN);

            panel.add(title, BorderLayout.NORTH);
            panel.add(scrollPane, BorderLayout.CENTER);

        } catch (SQLException e) {
            JLabel error = new JLabel("Error loading table: " + tableName, SwingConstants.CENTER);
            error.setForeground(Color.RED);
            panel.add(error, BorderLayout.CENTER);
            e.printStackTrace();
        }

        return panel;
    }
}
