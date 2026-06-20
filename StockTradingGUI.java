
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

class Stock {
    String symbol;
    double price;

    public Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
}

public class StockTradingGUI extends JFrame {

    private ArrayList<Stock> market = new ArrayList<>();
    private DefaultTableModel portfolioModel;
    private JLabel balanceLabel;
    private double balance = 100000;

    public StockTradingGUI() {
        setTitle("Stock Trading Platform");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Sample Stocks
        market.add(new Stock("TCS", 3800));
        market.add(new Stock("INFY", 1600));
        market.add(new Stock("RELIANCE", 2900));
        market.add(new Stock("WIPRO", 550));

        setLayout(new BorderLayout());

        // Market Table
        String[] marketCols = {"Symbol", "Price"};
        DefaultTableModel marketModel = new DefaultTableModel(marketCols, 0);

        for (Stock s : market) {
            marketModel.addRow(new Object[]{s.symbol, s.price});
        }

        JTable marketTable = new JTable(marketModel);
        add(new JScrollPane(marketTable), BorderLayout.NORTH);

        // Portfolio Table
        String[] portfolioCols = {"Symbol", "Quantity", "Price", "Value"};
        portfolioModel = new DefaultTableModel(portfolioCols, 0);

        JTable portfolioTable = new JTable(portfolioModel);
        add(new JScrollPane(portfolioTable), BorderLayout.CENTER);

        // Bottom Panel
        JPanel panel = new JPanel();

        JTextField qtyField = new JTextField(5);

        JButton buyBtn = new JButton("Buy");
        JButton sellBtn = new JButton("Sell");

        balanceLabel = new JLabel("Balance: ₹" + balance);

        panel.add(new JLabel("Quantity:"));
        panel.add(qtyField);
        panel.add(buyBtn);
        panel.add(sellBtn);
        panel.add(balanceLabel);

        add(panel, BorderLayout.SOUTH);

        // Buy Button
        buyBtn.addActionListener(e -> {
            int row = marketTable.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this,
                        "Select a stock first!");
                return;
            }

            try {
                int qty = Integer.parseInt(qtyField.getText());

                String symbol = marketModel.getValueAt(row, 0).toString();
                double price = Double.parseDouble(
                        marketModel.getValueAt(row, 1).toString());

                double cost = qty * price;

                if (cost > balance) {
                    JOptionPane.showMessageDialog(this,
                            "Insufficient Balance!");
                    return;
                }

                balance -= cost;
                balanceLabel.setText("Balance: ₹" + balance);

                portfolioModel.addRow(
                        new Object[]{symbol, qty, price, qty * price});

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Enter valid quantity!");
            }
        });

        // Sell Button
        sellBtn.addActionListener(e -> {

            int row = portfolioTable.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this,
                        "Select stock from portfolio!");
                return;
            }

            double value = Double.parseDouble(
                    portfolioModel.getValueAt(row, 3).toString());

            balance += value;
            balanceLabel.setText("Balance: ₹" + balance);

            portfolioModel.removeRow(row);

            JOptionPane.showMessageDialog(this,
                    "Stock Sold Successfully!");
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StockTradingGUI().setVisible(true);
        });
    }
}