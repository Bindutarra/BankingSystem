package frontend;

import service.BankService;
import model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {
        setTitle("Bank Login Portal - Apex Bank");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Gradient Background Panel
        JPanel background = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(15, 23, 42), getWidth(), getHeight(), new Color(30, 41, 59));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        background.setLayout(new GridBagLayout());

        // Login Card
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(new Color(30, 41, 59, 220)); // Semi-transparent card
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(71, 85, 105), 1, true),
                new EmptyBorder(40, 40, 40, 40)
        ));
        card.setPreferredSize(new Dimension(450, 520));
        card.setMaximumSize(new Dimension(450, 520));

        // Header Title
        JLabel title = new JLabel("APEX BANK");
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(new Color(241, 245, 249));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Enterprise Core Banking System");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(148, 163, 184));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Username section
        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        userLabel.setForeground(new Color(203, 213, 225));
        userLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField userField = new JTextField();
        userField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        userField.setPreferredSize(new Dimension(350, 40));
        userField.setMaximumSize(new Dimension(350, 40));
        userField.setBackground(new Color(15, 23, 42));
        userField.setForeground(Color.WHITE);
        userField.setCaretColor(Color.WHITE);
        userField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(71, 85, 105)),
                new EmptyBorder(5, 10, 5, 10)
        ));

        // Password section
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        passLabel.setForeground(new Color(203, 213, 225));
        passLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPasswordField passField = new JPasswordField();
        passField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        passField.setPreferredSize(new Dimension(350, 40));
        passField.setMaximumSize(new Dimension(350, 40));
        passField.setBackground(new Color(15, 23, 42));
        passField.setForeground(Color.WHITE);
        passField.setCaretColor(Color.WHITE);
        passField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(71, 85, 105)),
                new EmptyBorder(5, 10, 5, 10)
        ));

        // Login Button
        JButton loginBtn = new JButton("Login Securely");
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        loginBtn.setPreferredSize(new Dimension(350, 45));
        loginBtn.setMaximumSize(new Dimension(350, 45));
        loginBtn.setBackground(new Color(37, 99, 235));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Login Action
        User admin = new User("admin", "123", "ADMIN");
        User user = new User("user", "123", "USER");
        BankService service = AppContext.service;

        loginBtn.addActionListener(e -> {
            String username = userField.getText().trim();
            String password = new String(passField.getPassword()).trim();

            if (admin.validate(username, password)) {
                JOptionPane.showMessageDialog(this, "Admin Authenticated", "Success", JOptionPane.INFORMATION_MESSAGE);
                new AdminDashboard(service);
                dispose();
            } else if (user.validate(username, password)) {
                JOptionPane.showMessageDialog(this, "User Authenticated", "Success", JOptionPane.INFORMATION_MESSAGE);
                new UserDashboard(service);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials. Please try again.", "Authentication Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Add layout spacers and elements
        card.add(Box.createVerticalStrut(10));
        card.add(title);
        card.add(Box.createVerticalStrut(5));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(40));
        
        // Wrap label & field to force left alignment container
        JPanel userWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        userWrapper.setOpaque(false);
        userWrapper.add(userLabel);
        card.add(userWrapper);
        card.add(Box.createVerticalStrut(8));
        card.add(userField);
        
        card.add(Box.createVerticalStrut(20));
        
        JPanel passWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        passWrapper.setOpaque(false);
        passWrapper.add(passLabel);
        card.add(passWrapper);
        card.add(Box.createVerticalStrut(8));
        card.add(passField);

        card.add(Box.createVerticalStrut(40));
        card.add(loginBtn);

        background.add(card);
        add(background);
        setVisible(true);
    }
}