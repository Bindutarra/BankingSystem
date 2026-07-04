package frontend;

import service.BankService;
import model.Transaction;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TransactionViewFrame extends JFrame {

    public TransactionViewFrame(BankService service) {
        setTitle("Transaction Audit History");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(30, 30, 40));

        // Heading
        JLabel heading = new JLabel("TRANSACTION AUDIT LOGS", SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 32));
        heading.setForeground(new Color(240, 240, 240));
        heading.setBorder(BorderFactory.createEmptyBorder(25, 10, 25, 10));
        panel.add(heading, BorderLayout.NORTH);

        // Table Model
        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // read-only
            }
        };

        model.addColumn("Date & Time");
        model.addColumn("From Account");
        model.addColumn("To Account");
        model.addColumn("Tx Type");
        model.addColumn("Amount");

        // Load Data
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        List<Transaction> list = service.getTransactions();
        for (Transaction t : list) {
            String from = t.fromAcc == t.toAcc ? "N/A" : String.valueOf(t.fromAcc);
            if ("DEPOSIT".equals(t.type)) {
                from = "External";
            }
            String to = String.valueOf(t.toAcc);
            if ("WITHDRAW".equals(t.type)) {
                to = "External";
            }
            model.addRow(new Object[]{
                    t.time.format(formatter),
                    from,
                    to,
                    t.type,
                    "₹ " + String.format("%.2f", t.amount)
            });
        }

        // Table Customization
        JTable table = new JTable(model);
        table.setRowHeight(40);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
        table.getTableHeader().setBackground(new Color(41, 128, 185));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setGridColor(new Color(60, 60, 70));
        table.setShowGrid(true);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 50, 40, 50));
        scroll.getViewport().setBackground(new Color(30, 30, 40));
        panel.add(scroll, BorderLayout.CENTER);

        add(panel);
        setVisible(true);
    }
}