package frontend;

import service.BankService;
import model.Account;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class UserDashboard extends JFrame {

    public UserDashboard(BankService service) {
        setTitle("User Portal - Apex Bank");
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

        // Card Container
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(new Color(30, 41, 59, 220));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(71, 85, 105), 1, true),
                new EmptyBorder(40, 45, 40, 45)
        ));
        card.setPreferredSize(new Dimension(500, 520));
        card.setMaximumSize(new Dimension(500, 520));

        // Header Title
        JLabel title = new JLabel("APEX USER PORTAL");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(241, 245, 249));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Access secure banking services and transactions");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(148, 163, 184));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Account Input Section
        JLabel accLabel = new JLabel("Enter Your Account Number");
        accLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        accLabel.setForeground(new Color(203, 213, 225));
        accLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField accField = new JTextField();
        accField.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        accField.setPreferredSize(new Dimension(380, 45));
        accField.setMaximumSize(new Dimension(380, 45));
        accField.setBackground(new Color(15, 23, 42));
        accField.setForeground(Color.WHITE);
        accField.setCaretColor(Color.WHITE);
        accField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(71, 85, 105)),
                new EmptyBorder(5, 10, 5, 10)
        ));

        // Action Buttons
        JButton accessBtn = new JButton("Access Account Dashboard");
        accessBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        accessBtn.setPreferredSize(new Dimension(380, 45));
        accessBtn.setMaximumSize(new Dimension(380, 45));
        accessBtn.setBackground(new Color(37, 99, 235));
        accessBtn.setForeground(Color.WHITE);
        accessBtn.setFocusPainted(false);
        accessBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        accessBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton viewBtn = new JButton("View System Accounts Directory");
        viewBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        viewBtn.setPreferredSize(new Dimension(380, 40));
        viewBtn.setMaximumSize(new Dimension(380, 40));
        viewBtn.setBackground(new Color(51, 65, 85));
        viewBtn.setForeground(new Color(241, 245, 249));
        viewBtn.setFocusPainted(false);
        viewBtn.setBorder(BorderFactory.createLineBorder(new Color(71, 85, 105)));
        viewBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton logoutBtn = new JButton("Return to Login");
        logoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        logoutBtn.setPreferredSize(new Dimension(380, 40));
        logoutBtn.setMaximumSize(new Dimension(380, 40));
        logoutBtn.setBackground(new Color(153, 27, 27));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFocusPainted(false);
        logoutBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Listeners
        accessBtn.addActionListener(e -> {
            try {
                String val = accField.getText().trim();
                if (val.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter an account number.", "Field Required", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int accountNo = Integer.parseInt(val);
                Account account = service.find(accountNo);
                if (account == null) {
                    JOptionPane.showMessageDialog(this, "Account number " + accountNo + " does not exist.", "Account Not Found", JOptionPane.ERROR_MESSAGE);
                } else {
                    new UserTransactionFrame(service, accountNo);
                    accField.setText("");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid numeric account number.", "Invalid Format", JOptionPane.ERROR_MESSAGE);
            }
        });

        viewBtn.addActionListener(e -> new ViewAccountsFrame(service));
        logoutBtn.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        // Layout Assembly
        card.add(Box.createVerticalStrut(10));
        card.add(title);
        card.add(Box.createVerticalStrut(5));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(40));

        JPanel labelWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        labelWrapper.setOpaque(false);
        labelWrapper.add(accLabel);
        card.add(labelWrapper);
        card.add(Box.createVerticalStrut(8));
        card.add(accField);
        
        card.add(Box.createVerticalStrut(30));
        card.add(accessBtn);
        card.add(Box.createVerticalStrut(15));
        card.add(viewBtn);
        card.add(Box.createVerticalStrut(15));
        card.add(logoutBtn);

        background.add(card);
        add(background);
        setVisible(true);
    }
}