package GUI;

import org.example.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {

    private CardLayout cards = new CardLayout();
    private JPanel root = new JPanel(cards);
    private JTextArea orderArea = new JTextArea();
    private Order order;


    private JLabel createLogoLabel(int width) {
        java.net.URL url = getClass().getResource("/logo.png");
        if (url == null) {
            return new JLabel();   // logo not found, show nothing
        }

        ImageIcon icon = new ImageIcon(url);
        int height = icon.getIconHeight() * width / icon.getIconWidth();
        Image scaled = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new JLabel(new ImageIcon(scaled));
    }

    public MainFrame() {
        super("Queen City Pizza");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(850, 600);
        setLocationRelativeTo(null);

        java.net.URL iconUrl = getClass().getResource("/logo.png");
        if (iconUrl != null) {
            setIconImage(new ImageIcon(iconUrl).getImage());
        }

        root.add(buildHomePanel(), "home");
        root.add(buildOrderPanel(), "order");
        setContentPane(root);
    }

    // ---------- Home screen ----------
    private JPanel buildHomePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(HornetsTheme.PURPLE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 10, 10, 10);

        panel.add(createLogoLabel(250), gbc);
        panel.add(HornetsTheme.createLabel("QUEEN CITY PIZZA", HornetsTheme.TITLE_FONT, Color.WHITE), gbc);
        panel.add(HornetsTheme.createLabel("Buzz on in. Build your pie.", HornetsTheme.HEADER_FONT, HornetsTheme.TEAL), gbc);

        JButton newOrder = HornetsTheme.createButton("New Order", HornetsTheme.TEAL);
        JButton exit = HornetsTheme.createButton("Exit", HornetsTheme.SILVER);
        newOrder.addActionListener(e -> startOrder());
        exit.addActionListener(e -> System.exit(0));

        panel.add(newOrder, gbc);
        panel.add(exit, gbc);
        return panel;
    }

    // ---------- Order screen ----------
    private JPanel buildOrderPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel header = new JPanel();
        header.setBackground(HornetsTheme.TEAL);
        header.add(HornetsTheme.createLabel("Current Order", HornetsTheme.HEADER_FONT, Color.WHITE));
        panel.add(header, BorderLayout.NORTH);

        orderArea.setEditable(false);
        orderArea.setFont(HornetsTheme.RECEIPT_FONT);
        orderArea.setBackground(HornetsTheme.LIGHT);
        orderArea.setMargin(new Insets(10, 10, 10, 10));
        panel.add(new JScrollPane(orderArea), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new GridLayout(0, 1, 10, 10));
        buttons.setBackground(HornetsTheme.PURPLE);
        buttons.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JButton addPizza = HornetsTheme.createButton("Add Pizza", HornetsTheme.TEAL);
        JButton addSignature = HornetsTheme.createButton("Add Signature Pizza", HornetsTheme.TEAL);
        JButton addDrink = HornetsTheme.createButton("Add Drink", HornetsTheme.TEAL);
        JButton addSide = HornetsTheme.createButton("Add Side", HornetsTheme.TEAL);
        JButton checkout = HornetsTheme.createButton("Checkout", HornetsTheme.SILVER);
        JButton cancel = HornetsTheme.createButton("Cancel Order", HornetsTheme.SILVER);

        addPizza.addActionListener(e -> addPizza());
        addSignature.addActionListener(e -> addSignaturePizza());
        addDrink.addActionListener(e -> addDrink());
        addSide.addActionListener(e -> addSide());
        checkout.addActionListener(e -> checkout());
        cancel.addActionListener(e -> cancelOrder());

        buttons.add(addPizza);
        buttons.add(addSignature);
        buttons.add(addDrink);
        buttons.add(addSide);
        buttons.add(checkout);
        buttons.add(cancel);
        panel.add(buttons, BorderLayout.EAST);

        return panel;
    }

    // ---------- Actions ----------
    private void startOrder() {
        order = new Order();
        refreshOrder();
        cards.show(root, "order");
    }

    private void addPizza() {
        PizzaDialog dialog = new PizzaDialog(this);
        dialog.setVisible(true);   // blocks until the dialog closes
        Pizza pizza = dialog.getResult();
        if (pizza != null) {
            order.addItem(pizza);
            refreshOrder();
        }
    }

    private void addSignaturePizza() {
        SignaturePizzaDialog dialog = new SignaturePizzaDialog(this);
        dialog.setVisible(true);
        Pizza pizza = dialog.getResult();
        if (pizza != null) {
            order.addItem(pizza);
            refreshOrder();
        }
    }

    private void addDrink() {
        JComboBox<String> sizeBox = new JComboBox<>(PizzaMenu.drinkSizeNames);
        JComboBox<String> flavorBox = new JComboBox<>(PizzaMenu.drinkFlavors);
        Object[] message = {"Size:", sizeBox, "Flavor:", flavorBox};

        int option = JOptionPane.showConfirmDialog(this, message, "Add Drink",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (option == JOptionPane.OK_OPTION) {
            order.addItem(new Drink(sizeBox.getSelectedIndex(), (String) flavorBox.getSelectedItem()));
            refreshOrder();
        }
    }

    private void addSide() {
        JComboBox<String> sideBox = new JComboBox<>(PizzaMenu.mainSides);
        Object[] message = {
                String.format("Select your side ($%.2f each):", PizzaMenu.sidePrice),
                sideBox
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add Side",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (option == JOptionPane.OK_OPTION) {
            order.addItem(new MainSide((String) sideBox.getSelectedItem()));
            refreshOrder();
        }
    }

    private void checkout() {
        if (order.getItems().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Your order is empty. Add a pizza, a drink, or side first.",
                    "Empty Order", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JTextArea summary = new JTextArea(buildOrderText());
        summary.setFont(HornetsTheme.RECEIPT_FONT);
        summary.setEditable(false);

        int option = JOptionPane.showConfirmDialog(this, new JScrollPane(summary),
                "Confirm your order?", JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (option == JOptionPane.YES_OPTION) {
            if (ReceiptFileManager.writeOrder(order)) {
                JOptionPane.showMessageDialog(this, "Thank you! Your receipt was saved.");
                cards.show(root, "home");
            } else {
                JOptionPane.showMessageDialog(this, "Could not save the receipt.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cancelOrder() {
        int option = JOptionPane.showConfirmDialog(this, "Cancel this order?",
                "Cancel Order", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            cards.show(root, "home");
        }
    }

    // ---------- Display ----------
    private void refreshOrder() {
        orderArea.setText(buildOrderText());
        orderArea.setCaretPosition(orderArea.getDocument().getLength());
    }

    private String buildOrderText() {
        StringBuilder sb = new StringBuilder();
        List<OrderItem> items = order.getItems();

        if (items.isEmpty()) {
            sb.append(" (No items yet)\n");
        }

        for (int i = 0; i < items.size(); i++) {
            OrderItem item = items.get(i);
            sb.append(String.format("%2d. %-34s $%7.2f%n", i + 1, item.getName(), item.getPrice()));
            for (String detail : item.getDetails()) {
                sb.append("      ").append(detail).append("\n");
            }
        }

        sb.append("-------------------------------------------\n");
        sb.append(String.format("%-38s $%7.2f%n", "TOTAL", order.getTotal()));
        return sb.toString();
    }
}