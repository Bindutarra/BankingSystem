package frontend;

import service.BankService;
import model.Account;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ViewAccountsFrame extends JFrame {

    public ViewAccountsFrame(BankService service) {
        setTitle("Accounts Directory - Apex Bank");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(30, 30, 40));
        panel.setBorder(new EmptyBorder(30, 50, 40, 50));

        // Heading
        JLabel heading = new JLabel("ACCOUNTS DIRECTORY OVERVIEW", SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 30));
        heading.setForeground(new Color(240, 240, 240));
        heading.setBorder(BorderFactory.createEmptyBorder(10, 0, 25, 0));
        panel.add(heading, BorderLayout.NORTH);

        // Table Model
        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        model.addColumn("Account Number");
        model.addColumn("Customer Name");
        model.addColumn("Account Type");
        model.addColumn("Available Balance");

        // Table Customization
        JTable table = new JTable(model);
        table.setRowHeight(40);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
        table.getTableHeader().setBackground(new Color(41, 128, 185));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setGridColor(new Color(60, 60, 70));
        table.setShowGrid(true);

        // Load Data
        for (Account a : service.getAll()) {
            model.addRow(new Object[]{
                    "#" + a.getAccountNumber(),
                    a.getName(),
                    a.getType(),
                    "₹ " + String.format("%.2f", a.getBalance())
            });
        }

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(new Color(30, 30, 40));
        scroll.setBorder(BorderFactory.createLineBorder(new Color(60, 60, 70)));
        panel.add(scroll, BorderLayout.CENTER);

        // Back Button
        JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        southPanel.setOpaque(false);
        southPanel.setBorder(new EmptyBorder(25, 0, 0, 0));

        JButton closeBtn = new JButton("Close Directory");
        closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        closeBtn.setPreferredSize(new Dimension(200, 45));
        closeBtn.setBackground(new Color(51, 65, 85));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFocusPainted(false);
        closeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeBtn.addActionListener(e -> dispose());

        southPanel.add(closeBtn);
        panel.add(southPanel, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }
}