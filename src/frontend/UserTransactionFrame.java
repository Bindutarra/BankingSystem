package frontend;

import service.BankService;
import model.Account;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class UserTransactionFrame extends JFrame {

    private JLabel balanceLabel;

    public UserTransactionFrame(BankService service, int accountNo) {
        setTitle("Account Workspace - Apex Bank");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Account acc = service.find(accountNo);
        if (acc == null) {
            JOptionPane.showMessageDialog(this, "Account not found!", "Error", JOptionPane.ERROR_MESSAGE);
            dispose();
            return;
        }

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

        // Card Panel
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(new Color(30, 41, 59, 220));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(71, 85, 105), 1, true),
                new EmptyBorder(35, 40, 35, 40)
        ));
        card.setPreferredSize(new Dimension(550, 560));
        card.setMaximumSize(new Dimension(550, 560));

        // Heading
        JLabel heading = new JLabel("ACCOUNT DASHBOARD");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 26));
        heading.setForeground(new Color(241, 245, 249));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subHeading = new JLabel("Customer: " + acc.getName() + " | A/C: #" + acc.getAccountNumber() + " (" + acc.getType() + ")");
        subHeading.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subHeading.setForeground(new Color(148, 163, 184));
        subHeading.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Balance Card
        JPanel balancePanel = new JPanel();
        balancePanel.setLayout(new BoxLayout(balancePanel, BoxLayout.Y_AXIS));
        balancePanel.setBackground(new Color(15, 23, 42));
        balancePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(51, 65, 85), 1, true),
                new EmptyBorder(15, 20, 15, 20)
        ));
        balancePanel.setPreferredSize(new Dimension(450, 100));
        balancePanel.setMaximumSize(new Dimension(450, 100));
        balancePanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel balTitle = new JLabel("AVAILABLE BALANCE");
        balTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        balTitle.setForeground(new Color(148, 163, 184));
        balTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        balanceLabel = new JLabel("₹ " + String.format("%.2f", acc.getBalance()));
        balanceLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        balanceLabel.setForeground(new Color(52, 211, 153));
        balanceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        balancePanel.add(balTitle);
        balancePanel.add(Box.createVerticalStrut(5));
        balancePanel.add(balanceLabel);

        // Input Field Section
        JLabel amountLabel = new JLabel("Enter Transaction Amount");
        amountLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        amountLabel.setForeground(new Color(203, 213, 225));
        amountLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField amountField = new JTextField();
        amountField.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        amountField.setPreferredSize(new Dimension(450, 45));
        amountField.setMaximumSize(new Dimension(450, 45));
        amountField.setBackground(new Color(15, 23, 42));
        amountField.setForeground(Color.WHITE);
        amountField.setCaretColor(Color.WHITE);
        amountField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(71, 85, 105)),
                new EmptyBorder(5, 10, 5, 10)
        ));

        // Buttons Layout
        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        btnPanel.setOpaque(false);
        btnPanel.setPreferredSize(new Dimension(450, 50));
        btnPanel.setMaximumSize(new Dimension(450, 50));

        JButton depositBtn = new JButton("Deposit");
        depositBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        depositBtn.setBackground(new Color(5, 150, 105));
        depositBtn.setForeground(Color.WHITE);
        depositBtn.setFocusPainted(false);
        depositBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton withdrawBtn = new JButton("Withdraw");
        withdrawBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        withdrawBtn.setBackground(new Color(220, 38, 38));
        withdrawBtn.setForeground(Color.WHITE);
        withdrawBtn.setFocusPainted(false);
        withdrawBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnPanel.add(depositBtn);
        btnPanel.add(withdrawBtn);

        // Close Frame Button
        JButton closeBtn = new JButton("Back to Workspace");
        closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        closeBtn.setPreferredSize(new Dimension(450, 40));
        closeBtn.setMaximumSize(new Dimension(450, 40));
        closeBtn.setBackground(new Color(51, 65, 85));
        closeBtn.setForeground(new Color(241, 245, 249));
        closeBtn.setFocusPainted(false);
        closeBtn.setBorder(BorderFactory.createLineBorder(new Color(71, 85, 105)));
        closeBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        closeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Handlers
        depositBtn.addActionListener(e -> {
            try {
                String val = amountField.getText().trim();
                if (val.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Enter amount to deposit.", "Field Required", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                double amt = Double.parseDouble(val);
                if (amt <= 0) {
                    JOptionPane.showMessageDialog(this, "Amount must be greater than zero.", "Invalid Amount", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                service.deposit(accountNo, amt);
                JOptionPane.showMessageDialog(this, "Successfully deposited ₹ " + amt, "Deposit Success", JOptionPane.INFORMATION_MESSAGE);
                refreshBalance(service, accountNo);
                amountField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid numeric amount.", "Format Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        withdrawBtn.addActionListener(e -> {
            try {
                String val = amountField.getText().trim();
                if (val.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Enter amount to withdraw.", "Field Required", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                double amt = Double.parseDouble(val);
                if (amt <= 0) {
                    JOptionPane.showMessageDialog(this, "Amount must be greater than zero.", "Invalid Amount", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Account currentAcc = service.find(accountNo);
                double availableFunds = currentAcc.getBalance();
                if ("CURRENT".equals(currentAcc.getType())) {
                    availableFunds += 5000; // Account overdraft
                }
                if (availableFunds < amt) {
                    JOptionPane.showMessageDialog(this, "Insufficient balance to process withdrawal.", "Withdrawal Denied", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                service.withdraw(accountNo, amt);
                JOptionPane.showMessageDialog(this, "Successfully withdrew ₹ " + amt, "Withdraw Success", JOptionPane.INFORMATION_MESSAGE);
                refreshBalance(service, accountNo);
                amountField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid numeric amount.", "Format Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        closeBtn.addActionListener(e -> dispose());

        // Assembly
        card.add(Box.createVerticalStrut(10));
        card.add(heading);
        card.add(Box.createVerticalStrut(5));
        card.add(subHeading);
        card.add(Box.createVerticalStrut(30));
        card.add(balancePanel);
        card.add(Box.createVerticalStrut(30));

        JPanel labelWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        labelWrapper.setOpaque(false);
        labelWrapper.add(amountLabel);
        card.add(labelWrapper);
        card.add(Box.createVerticalStrut(8));
        card.add(amountField);
        
        card.add(Box.createVerticalStrut(35));
        card.add(btnPanel);
        card.add(Box.createVerticalStrut(20));
        card.add(closeBtn);

        background.add(card);
        add(background);
        setVisible(true);
    }

    private void refreshBalance(BankService service, int accNo) {
        Account acc = service.find(accNo);
        if (acc != null) {
            balanceLabel.setText("₹ " + String.format("%.2f", acc.getBalance()));
        }
    }
}