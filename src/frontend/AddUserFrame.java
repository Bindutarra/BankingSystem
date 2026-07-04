package frontend;

import service.BankService;
import model.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AddUserFrame extends JFrame {

    public AddUserFrame(BankService service) {
        setTitle("Create System User - Apex Bank");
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
        card.setPreferredSize(new Dimension(520, 500));
        card.setMaximumSize(new Dimension(520, 500));

        // Heading
        JLabel title = new JLabel("CREATE SYSTEM USER");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(241, 245, 249));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Create a new bank customer with empty initial balance");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(148, 163, 184));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Name
        JLabel nameLabel = new JLabel("Customer Full Name");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nameLabel.setForeground(new Color(203, 213, 225));
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField nameField = new JTextField();
        nameField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        nameField.setPreferredSize(new Dimension(420, 40));
        nameField.setMaximumSize(new Dimension(420, 40));
        nameField.setBackground(new Color(15, 23, 42));
        nameField.setForeground(Color.WHITE);
        nameField.setCaretColor(Color.WHITE);
        nameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(71, 85, 105)),
                new EmptyBorder(5, 10, 5, 10)
        ));

        // Type
        JLabel typeLabel = new JLabel("Account Category Type");
        typeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        typeLabel.setForeground(new Color(203, 213, 225));
        typeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JComboBox<String> typeBox = new JComboBox<>(new String[]{"SAVINGS", "CURRENT", "FD"});
        typeBox.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        typeBox.setPreferredSize(new Dimension(420, 40));
        typeBox.setMaximumSize(new Dimension(420, 40));
        typeBox.setBackground(new Color(15, 23, 42));
        typeBox.setForeground(Color.WHITE);

        // Buttons
        JButton saveBtn = new JButton("Register Customer");
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        saveBtn.setPreferredSize(new Dimension(420, 45));
        saveBtn.setMaximumSize(new Dimension(420, 45));
        saveBtn.setBackground(new Color(37, 99, 235));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFocusPainted(false);
        saveBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        saveBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton closeBtn = new JButton("Close Form");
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
        saveBtn.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                String type = (String) typeBox.getSelectedItem();

                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter customer name.", "Name Required", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                Account acc = AccountFactory.create(type, 0, name, 0.0);
                service.add(acc);

                JOptionPane.showMessageDialog(this, "User customer created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                nameField.setText("");
                typeBox.setSelectedIndex(0);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "System Error: " + ex.getMessage(), "Registration Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        closeBtn.addActionListener(e -> dispose());

        // Assembly
        card.add(Box.createVerticalStrut(10));
        card.add(title);
        card.add(Box.createVerticalStrut(5));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(30));

        JPanel nameWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        nameWrapper.setOpaque(false);
        nameWrapper.add(nameLabel);
        card.add(nameWrapper);
        card.add(Box.createVerticalStrut(6));
        card.add(nameField);

        card.add(Box.createVerticalStrut(20));

        JPanel typeWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        typeWrapper.setOpaque(false);
        typeWrapper.add(typeLabel);
        card.add(typeWrapper);
        card.add(Box.createVerticalStrut(6));
        card.add(typeBox);

        card.add(Box.createVerticalStrut(35));
        card.add(saveBtn);
        card.add(Box.createVerticalStrut(12));
        card.add(closeBtn);

        background.add(card);
        add(background);
        setVisible(true);
    }
}