package com.smartcrm;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class LoginFrm extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnClear;

    public LoginFrm() {
        initUI();
    }

    private void initUI() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("SmartCRM - Login");
        setSize(1000, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        Color bgColor = Color.decode("#F4F6F9");
        Color cardColor = Color.WHITE;
        Color primaryColor = Color.decode("#1E3A5F");
        Color accentColor = Color.decode("#2F6FED");
        Color borderColor = Color.decode("#D9E2EC");
        Color textColor = Color.decode("#1F2937");
        Color subTextColor = Color.decode("#6B7280");

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(bgColor);
        setContentPane(mainPanel);

        JPanel cardPanel = new JPanel(null);
        cardPanel.setPreferredSize(new Dimension(520, 430));
        cardPanel.setBackground(cardColor);
        cardPanel.setBorder(new CompoundBorder(
                new LineBorder(borderColor, 1, true),
                new EmptyBorder(0, 0, 0, 0)
        ));

        JLabel lblTitle = new JLabel("SmartCRM", SwingConstants.CENTER);
        lblTitle.setBounds(90, 35, 340, 45);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblTitle.setForeground(primaryColor);

        JLabel lblSubtitle = new JLabel("Customer Relationship Management System", SwingConstants.CENTER);
        lblSubtitle.setBounds(65, 82, 390, 24);
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitle.setForeground(subTextColor);

        JLabel userIconLabel = new JLabel(loadIcon("/com/smartcrm/images/user.png", 20, 20));
        userIconLabel.setBounds(60, 138, 24, 24);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setBounds(95, 135, 150, 28);
        lblUsername.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblUsername.setForeground(textColor);

        txtUsername = new JTextField();
        txtUsername.setBounds(60, 170, 400, 46);
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtUsername.setBorder(new CompoundBorder(
                new LineBorder(borderColor, 1, true),
                new EmptyBorder(0, 12, 0, 12)
        ));

        JLabel lockIconLabel = new JLabel(loadIcon("/com/smartcrm/images/lock.png", 20, 20));
        lockIconLabel.setBounds(60, 243, 24, 24);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(95, 240, 150, 28);
        lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblPassword.setForeground(textColor);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(60, 275, 400, 46);
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtPassword.setBorder(new CompoundBorder(
                new LineBorder(borderColor, 1, true),
                new EmptyBorder(0, 12, 0, 12)
        ));

        btnLogin = new JButton("Login");
        btnLogin.setBounds(60, 350, 190, 48);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setBackground(accentColor);
        btnLogin.setFocusPainted(false);
        btnLogin.setBorderPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnClear = new JButton("Clear");
        btnClear.setBounds(270, 350, 190, 48);
        btnClear.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnClear.setForeground(textColor);
        btnClear.setBackground(Color.WHITE);
        btnClear.setFocusPainted(false);
        btnClear.setBorder(new LineBorder(borderColor, 1, true));
        btnClear.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel lblFooter = new JLabel("© 2026 SmartCRM", SwingConstants.CENTER);
        lblFooter.setBounds(160, 405, 200, 20);
        lblFooter.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblFooter.setForeground(subTextColor);

        cardPanel.add(lblTitle);
        cardPanel.add(lblSubtitle);

        cardPanel.add(userIconLabel);
        cardPanel.add(lblUsername);
        cardPanel.add(txtUsername);

        cardPanel.add(lockIconLabel);
        cardPanel.add(lblPassword);
        cardPanel.add(txtPassword);

        cardPanel.add(btnLogin);
        cardPanel.add(btnClear);
        cardPanel.add(lblFooter);

        mainPanel.add(cardPanel);

        btnClear.addActionListener(e -> {
            txtUsername.setText("");
            txtPassword.setText("");
            txtUsername.requestFocus();
        });

        btnLogin.addActionListener(e -> login());

        getRootPane().setDefaultButton(btnLogin);
    }

    private ImageIcon loadIcon(String path, int width, int height) {
        java.net.URL imageUrl = getClass().getResource(path);

        if (imageUrl == null) {
            System.out.println("Icon not found: " + path);
            return null;
        }

        ImageIcon originalIcon = new ImageIcon(imageUrl);
        Image scaledImage = originalIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }

    private void login() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password.",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (username.equals("admin") && password.equals("admin")) {
            JOptionPane.showMessageDialog(
                    this,
                    "Login successful!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            new MainFrm().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password.",
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrm().setVisible(true));
    }
}