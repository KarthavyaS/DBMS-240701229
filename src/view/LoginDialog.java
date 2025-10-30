package src.view;

import javax.swing.*;
import java.awt.*;

public class LoginDialog extends JDialog {

    private boolean succeeded;

    public LoginDialog(Frame parent) {
        super(parent, "Administrator Login", true);

        // ===== Main window setup =====
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(600, 400); // increased window size
        setLocationRelativeTo(parent);
        setResizable(true);

        // ===== Top panel with Exit button =====
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        JButton btnExit = new JButton("Exit");
        btnExit.addActionListener(e -> System.exit(0));
        topPanel.add(btnExit);
        add(topPanel, BorderLayout.NORTH);

        // ===== Center panel for login form =====
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60)); // larger padding
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.BOTH; // expand components

        // Username
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        JTextField tfUsername = new JTextField();
        panel.add(tfUsername, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        JPasswordField pfPassword = new JPasswordField();
        panel.add(pfPassword, gbc);

        // Buttons panel
        gbc.gridx = 0;
        gbc.gridy = 2;
        JButton btnCancel = new JButton("Cancel");
        panel.add(btnCancel, gbc);

        gbc.gridx = 1;
        JButton btnLogin = new JButton("Login");
        panel.add(btnLogin, gbc);

        add(panel, BorderLayout.CENTER);

        // ===== Actions =====
        btnLogin.addActionListener(e -> {
            String username = tfUsername.getText().trim();
            String password = new String(pfPassword.getPassword()).trim();

            if ("admin".equals(username) && "admin123".equals(password)) {
                succeeded = true;
                dispose();
            } else {
                JOptionPane.showMessageDialog(LoginDialog.this,
                        "Invalid username or password",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE);
                tfUsername.setText("");
                pfPassword.setText("");
                succeeded = false;
            }
        });

        btnCancel.addActionListener(e -> {
            succeeded = false;
            dispose();
        });
    }

    public boolean isSucceeded() {
        return succeeded;
    }
}
