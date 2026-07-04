package frontend;

import service.BankService;
import model.Account;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TransactionFrame extends JFrame {

    public TransactionFrame(BankService service) {
        setTitle("Secure Transfer - Apex Bank");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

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
                new EmptyBorder(35, 45, 35, 45)
        ));
        card.setPreferredSize(new Dimension(520, 580));
        card.setMaximumSize(new Dimension(520, 580));

        // Heading
        JLabel title = new JLabel("SECURE FUNDS TRANSFER");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(241, 245, 249));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Transfer funds between internal system accounts instantly");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(148, 163, 184));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // From
        JLabel fromLabel = new JLabel("Source Account Number (From)");
        fromLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        fromLabel.setForeground(new Color(203, 213, 225));
        fromLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField fromField = new JTextField();
        fromField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        fromField.setPreferredSize(new Dimension(420, 40));
        fromField.setMaximumSize(new Dimension(420, 40));
        fromField.setBackground(new Color(15, 23, 42));
        fromField.setForeground(Color.WHITE);
        fromField.setCaretColor(Color.WHITE);
        fromField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(71, 85, 105)),
                new EmptyBorder(5, 10, 5, 10)
        ));

        // To
        JLabel toLabel = new JLabel("Destination Account Number (To)");
        toLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        toLabel.setForeground(new Color(203, 213, 225));
        toLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField toField = new JTextField();
        toField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        toField.setPreferredSize(new Dimension(420, 40));
        toField.setMaximumSize(new Dimension(420, 40));
        toField.setBackground(new Color(15, 23, 42));
        toField.setForeground(Color.WHITE);
        toField.setCaretColor(Color.WHITE);
        toField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(71, 85, 105)),
                new EmptyBorder(5, 10, 5, 10)
        ));

        // Amount
        JLabel amountLabel = new JLabel("Transfer Amount");
        amountLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        amountLabel.setForeground(new Color(203, 213, 225));
        amountLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField amountField = new JTextField();
        amountField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        amountField.setPreferredSize(new Dimension(420, 40));
        amountField.setMaximumSize(new Dimension(420, 40));
        amountField.setBackground(new Color(15, 23, 42));
        amountField.setForeground(Color.WHITE);
        amountField.setCaretColor(Color.WHITE);
        amountField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(71, 85, 105)),
                new EmptyBorder(5, 10, 5, 10)
        ));

        // Buttons
        JButton transferBtn = new JButton("Authorize Transfer");
        transferBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        transferBtn.setPreferredSize(new Dimension(420, 45));
        transferBtn.setMaximumSize(new Dimension(420, 45));
        transferBtn.setBackground(new Color(37, 99, 235));
        transferBtn.setForeground(Color.WHITE);
        transferBtn.setFocusPainted(false);
        transferBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        transferBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton closeBtn = new JButton("Cancel");
        closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        closeBtn.setPreferredSize(new Dimension(420, 40));
        closeBtn.setMaximumSize(new Dimension(420, 40));
        closeBtn.setBackground(new Color(51, 65, 85));
        closeBtn.setForeground(new Color(241, 245, 249));
        closeBtn.setFocusPainted(false);
        closeBtn.setBorder(BorderFactory.createLineBorder(new Color(71, 85, 105)));
        closeBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        closeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Action Listener
        transferBtn.addActionListener(e -> {
            try {
                String fromText = fromField.getText().trim();
                String toText = toField.getText().trim();
                String amtText = amountField.getText().trim();

                if (fromText.isEmpty() || toText.isEmpty() || amtText.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "All input fields are required.", "Fields Omitted", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int fromAcc = Integer.parseInt(fromText);
                int toAcc = Integer.parseInt(toText);
                double amount = Double.parseDouble(amtText);

                if (fromAcc == toAcc) {
                    JOptionPane.showMessageDialog(this, "Source and destination accounts must be different.", "Transaction Terminated", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (amount <= 0) {
                    JOptionPane.showMessageDialog(this, "Transfer amount must be positive.", "Invalid Amount", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Account source = service.find(fromAcc);
                Account dest = service.find(toAcc);

                if (source == null) {
                    JOptionPane.showMessageDialog(this, "Source account #" + fromAcc + " not found.", "Account Missing", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (dest == null) {
                    JOptionPane.showMessageDialog(this, "Destination account #" + toAcc + " not found.", "Account Missing", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                double allowedLimit = source.getBalance();
                if ("CURRENT".equals(source.getType())) {
                    allowedLimit += 5000;
                }

                if (allowedLimit < amount) {
                    JOptionPane.showMessageDialog(this, "Insufficient balance in source account to process transfer.", "Transfer Failed", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                service.transfer(fromAcc, toAcc, amount);
                JOptionPane.showMessageDialog(this, "Successfully transferred ₹ " + amount + "\nfrom #" + fromAcc + " to #" + toAcc, "Transfer Complete", JOptionPane.INFORMATION_MESSAGE);

                fromField.setText("");
                toField.setText("");
                amountField.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numeric account numbers and amounts.", "Format Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "System Error: " + ex.getMessage(), "Transfer Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        closeBtn.addActionListener(e -> dispose());

        // Assembly
        card.add(Box.createVerticalStrut(10));
        card.add(title);
        card.add(Box.createVerticalStrut(5));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(30));

        JPanel fromWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        fromWrapper.setOpaque(false);
        fromWrapper.add(fromLabel);
        card.add(fromWrapper);
        card.add(Box.createVerticalStrut(6));
        card.add(fromField);

        card.add(Box.createVerticalStrut(15));

        JPanel toWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        toWrapper.setOpaque(false);
        toWrapper.add(toLabel);
        card.add(toWrapper);
        card.add(Box.createVerticalStrut(6));
        card.add(toField);

        card.add(Box.createVerticalStrut(15));

        JPanel amtWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        amtWrapper.setOpaque(false);
        amtWrapper.add(amountLabel);
        card.add(amtWrapper);
        card.add(Box.createVerticalStrut(6));
        card.add(amountField);

        card.add(Box.createVerticalStrut(35));
        card.add(transferBtn);
        card.add(Box.createVerticalStrut(12));
        card.add(closeBtn);

        background.add(card);
        add(background);
        setVisible(true);
    }
}