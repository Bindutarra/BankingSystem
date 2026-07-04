package frontend;

import service.BankService;
import model.Account;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AdminDashboard extends JFrame {

    public AdminDashboard(BankService service) {
        setTitle("Admin Portal - Apex Bank");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main Layout Container
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(15, 23, 42));

        // ================= SIDEBAR =================
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(15, 23, 42));
        sidebar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(51, 65, 85)),
                new EmptyBorder(30, 20, 30, 20)
        ));
        sidebar.setPreferredSize(new Dimension(280, getHeight()));

        JLabel logo = new JLabel("APEX ADMIN");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        logo.setForeground(new Color(248, 250, 252));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel logoSub = new JLabel("Core Management v1.0");
        logoSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        logoSub.setForeground(new Color(148, 163, 184));
        logoSub.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(logoSub);
        sidebar.add(Box.createVerticalStrut(40));

        // Sidebar Navigation Buttons
        JButton addAcc = createSidebarBtn("Add Account");
        JButton viewAcc = createSidebarBtn("View Accounts");
        JButton interest = createSidebarBtn("Apply Interest");
        JButton transfer = createSidebarBtn("Transfer Money");
        JButton tx = createSidebarBtn("Transactions");
        JButton addUser = createSidebarBtn("Add User");

        JButton[] navButtons = {addAcc, viewAcc, interest, transfer, tx, addUser};
        for (JButton btn : navButtons) {
            sidebar.add(btn);
            sidebar.add(Box.createVerticalStrut(15));
        }

        // Add Logout at bottom
        sidebar.add(Box.createVerticalGlue());
        JButton logout = createSidebarBtn("Logout Securely");
        logout.setBackground(new Color(220, 38, 38));
        logout.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });
        sidebar.add(logout);

        // ================= CONTENT WORKSPACE =================
        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(new Color(30, 41, 59));
        content.setBorder(new EmptyBorder(40, 40, 40, 40));

        // Header Section
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        JLabel headerTitle = new JLabel("ADMIN SYSTEM OVERVIEW");
        headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        headerTitle.setForeground(new Color(241, 245, 249));

        JLabel headerSub = new JLabel("Real-time monitoring, accounting, and transaction management");
        headerSub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        headerSub.setForeground(new Color(148, 163, 184));

        headerPanel.add(headerTitle, BorderLayout.NORTH);
        headerPanel.add(headerSub, BorderLayout.SOUTH);
        content.add(headerPanel, BorderLayout.NORTH);

        // Main Dashboard Grid
        JPanel bodyPanel = new JPanel(new GridBagLayout());
        bodyPanel.setOpaque(false);
        bodyPanel.setBorder(new EmptyBorder(30, 0, 0, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(10, 10, 10, 10);

        // Fetch Metrics
        int totalAccounts = service.getAll().size();
        double totalBalance = service.getAll().stream().mapToDouble(Account::getBalance).sum();
        int totalTx = service.getTransactions().size();

        // Cards Panel (Metric Overview Row)
        JPanel cardsPanel = new JPanel(new GridLayout(1, 4, 20, 0));
        cardsPanel.setOpaque(false);
        cardsPanel.add(createMetricCard("Total Accounts", String.valueOf(totalAccounts), "📂", new Color(37, 99, 235)));
        cardsPanel.add(createMetricCard("Total Balance", "₹ " + String.format("%.2f", totalBalance), "💰", new Color(5, 150, 105)));
        cardsPanel.add(createMetricCard("Total Transactions", String.valueOf(totalTx), "🔄", new Color(217, 119, 6)));
        cardsPanel.add(createMetricCard("Active System Users", String.valueOf(totalAccounts), "👤", new Color(124, 58, 237)));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.weighty = 0.3;
        bodyPanel.add(cardsPanel, gbc);

        // Interactive Visual Chart Panel
        JPanel chartCard = new JPanel(new BorderLayout());
        chartCard.setBackground(new Color(15, 23, 42));
        chartCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(51, 65, 85), 1, true),
                new EmptyBorder(25, 25, 25, 25)
        ));

        JLabel chartLabel = new JLabel("Database Metrics Visualization");
        chartLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        chartLabel.setForeground(new Color(241, 245, 249));
        chartLabel.setBorder(new EmptyBorder(0, 0, 15, 0));
        chartCard.add(chartLabel, BorderLayout.NORTH);

        JPanel barChart = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = getWidth();
                int h = getHeight();

                // Draw background grid lines
                g2.setColor(new Color(30, 41, 59));
                for (int i = 50; i < h - 50; i += 50) {
                    g2.drawLine(80, i, w - 50, i);
                }

                int numAcc = service.getAll().size();
                int numTx = service.getTransactions().size();
                int maxVal = Math.max(Math.max(numAcc, numTx), 5);

                // Calculations
                int axisX = 80;
                int axisY = h - 50;
                int chartWidth = w - 150;
                int chartHeight = h - 100;

                // Axis Lines
                g2.setColor(new Color(71, 85, 105));
                g2.setStroke(new BasicStroke(2));
                g2.drawLine(axisX, 30, axisX, axisY); // Y Axis
                g2.drawLine(axisX, axisY, w - 40, axisY); // X Axis

                // Draw Bars
                int barWidth = 80;
                int gap = 120;

                // Bar 1: Accounts
                int bar1Height = (int) (((double) numAcc / maxVal) * (chartHeight - 40));
                g2.setPaint(new GradientPaint(0, axisY - bar1Height, new Color(45, 212, 191), 0, axisY, new Color(13, 148, 136)));
                g2.fillRoundRect(axisX + 80, axisY - bar1Height, barWidth, bar1Height, 8, 8);

                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 14));
                g2.drawString(String.valueOf(numAcc), axisX + 110, axisY - bar1Height - 10);
                g2.setColor(new Color(148, 163, 184));
                g2.drawString("Accounts", axisX + 90, axisY + 25);

                // Bar 2: Transactions
                int bar2Height = (int) (((double) numTx / maxVal) * (chartHeight - 40));
                g2.setPaint(new GradientPaint(0, axisY - bar2Height, new Color(52, 211, 153), 0, axisY, new Color(5, 150, 105)));
                g2.fillRoundRect(axisX + 80 + barWidth + gap, axisY - bar2Height, barWidth, bar2Height, 8, 8);

                g2.setColor(Color.WHITE);
                g2.drawString(String.valueOf(numTx), axisX + 80 + barWidth + gap + 30, axisY - bar2Height - 10);
                g2.setColor(new Color(148, 163, 184));
                g2.drawString("Transactions", axisX + 80 + barWidth + gap + 15, axisY + 25);
            }
        };
        barChart.setBackground(new Color(15, 23, 42));
        chartCard.add(barChart, BorderLayout.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.weighty = 0.7;
        bodyPanel.add(chartCard, gbc);

        content.add(bodyPanel, BorderLayout.CENTER);

        // Add actions
        addAcc.addActionListener(e -> new AddAccountFrame(service));
        viewAcc.addActionListener(e -> new ViewAccountsFrame(service));
        addUser.addActionListener(e -> new AddUserFrame(service));
        transfer.addActionListener(e -> new TransactionFrame(service));
        tx.addActionListener(e -> new TransactionViewFrame(service));

        interest.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to apply interest to all accounts?\nThis will modify users database values.",
                    "Apply System Interest", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                service.applyInterest();
                JOptionPane.showMessageDialog(this, "Interest applied successfully to all accounts!");
                repaint();
            }
        });

        // Assemble Dashboard
        mainPanel.add(sidebar, BorderLayout.WEST);
        mainPanel.add(content, BorderLayout.CENTER);
        add(mainPanel);

        setVisible(true);
    }

    private JButton createSidebarBtn(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.BOLD, 15));
        b.setBackground(new Color(30, 41, 59));
        b.setForeground(new Color(241, 245, 249));
        b.setPreferredSize(new Dimension(240, 45));
        b.setMaximumSize(new Dimension(240, 45));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createLineBorder(new Color(51, 65, 85), 1, true));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Simple hover states are handled by FlatLaf theme automatically.
        return b;
    }

    private JPanel createMetricCard(String title, String value, String icon, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(15, 23, 42));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, accentColor),
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(51, 65, 85), 1, true),
                        new EmptyBorder(15, 20, 15, 20)
                )
        ));

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI", Font.PLAIN, 32));
        iconLabel.setForeground(accentColor);

        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setOpaque(false);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        titleLabel.setForeground(new Color(148, 163, 184));

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        valueLabel.setForeground(Color.WHITE);

        textPanel.add(titleLabel);
        textPanel.add(valueLabel);

        card.add(textPanel, BorderLayout.CENTER);
        card.add(iconLabel, BorderLayout.EAST);

        return card;
    }
}