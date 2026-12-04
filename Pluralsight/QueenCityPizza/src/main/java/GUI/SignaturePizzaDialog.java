package GUI;

import org.example.*;

import javax.swing.*;
import java.awt.*;

public class SignaturePizzaDialog extends JDialog {

    private Pizza result;
    private SignaturePizza pizza;

    private JComboBox<String> signatureBox = new JComboBox<>(SignaturePizzaFactory.NAMES);
    private JComboBox<String> sizeBox;
    private DefaultListModel<String> listModel = new DefaultListModel<>();
    private JList<String> toppingList = new JList<>(listModel);
    private JLabel priceLabel = HornetsTheme.createLabel("", HornetsTheme.HEADER_FONT, Color.WHITE);

    public SignaturePizzaDialog(JFrame parent) {
        super(parent, "Signature Pizzas", true);
        setLayout(new BorderLayout());
        getContentPane().setBackground(HornetsTheme.LIGHT);

        // Size dropdown starts with a placeholder so there is no default size
        String[] sizeOptions = new String[PizzaMenu.sizeNames.length + 1];
        sizeOptions[0] = "-- Select a size --";
        for (int i = 0; i < PizzaMenu.sizeNames.length; i++) {
            sizeOptions[i + 1] = PizzaMenu.sizeNames[i];
        }
        sizeBox = new JComboBox<>(sizeOptions);

        // Top: which pizza + size
        JPanel top = new JPanel(new GridLayout(2, 2, 8, 8));
        top.setBackground(HornetsTheme.LIGHT);
        top.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        top.add(new JLabel("Signature pizza:"));
        top.add(signatureBox);
        top.add(new JLabel("Size:"));
        top.add(sizeBox);
        add(top, BorderLayout.NORTH);

        // Center: ingredient list
        toppingList.setFont(HornetsTheme.RECEIPT_FONT);
        JScrollPane scroll = new JScrollPane(toppingList);
        scroll.setBorder(BorderFactory.createTitledBorder("Ingredients"));
        add(scroll, BorderLayout.CENTER);

        // Right: add / remove
        JButton addTopping = HornetsTheme.createButton("Add Topping", HornetsTheme.TEAL);
        JButton removeTopping = HornetsTheme.createButton("Remove Selected", HornetsTheme.SILVER);
        addTopping.addActionListener(e -> addTopping());
        removeTopping.addActionListener(e -> removeTopping());

        JPanel side = new JPanel(new GridLayout(0, 1, 10, 10));
        side.setBackground(HornetsTheme.LIGHT);
        side.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        side.add(addTopping);
        side.add(removeTopping);
        add(side, BorderLayout.EAST);

        // Bottom: price + buttons
        JButton ok = HornetsTheme.createButton("Add to Order", HornetsTheme.TEAL);
        JButton cancel = HornetsTheme.createButton("Cancel", HornetsTheme.SILVER);
        ok.addActionListener(e -> {
            if (sizeBox.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Please select a size.");
                return;
            }
            result = pizza;
            dispose();
        });
        cancel.addActionListener(e -> dispose());

        JPanel bottom = new JPanel();
        bottom.setBackground(HornetsTheme.PURPLE);
        bottom.add(priceLabel);
        bottom.add(ok);
        bottom.add(cancel);
        add(bottom, BorderLayout.SOUTH);

        // Listeners
        signatureBox.addActionListener(e -> loadSignature(signatureBox.getSelectedIndex()));
        sizeBox.addActionListener(e -> {
            int chosen = sizeBox.getSelectedIndex() - 1;
            if (chosen >= 0) {
                pizza.setSize(chosen);
            }
            refresh();
        });

        loadSignature(0);
        setSize(700, 450);
        setLocationRelativeTo(parent);
    }

    private void loadSignature(int index) {
        // Keep the size the customer already picked; use 0 only as a placeholder
        int chosen = Math.max(sizeBox.getSelectedIndex() - 1, 0);
        pizza = SignaturePizzaFactory.create(index, chosen);
        refresh();
    }

    private void refresh() {
        listModel.clear();
        listModel.addElement("Crust: " + pizza.getCrust());
        for (ToppingSelection selection : pizza.getToppings()) {
            listModel.addElement(selection.getDescription());
        }

        if (sizeBox.getSelectedIndex() == 0) {
            priceLabel.setText("Select a size to see the price   ");
        } else {
            priceLabel.setText(String.format("Price: $%.2f   ", pizza.getPrice()));
        }
    }

    private void addTopping() {
        JComboBox<String> categoryBox = new JComboBox<>(PizzaMenu.category);
        JComboBox<String> toppingBox = new JComboBox<>(PizzaMenu.toppingNames[0]);
        JSpinner extras = new JSpinner(new SpinnerNumberModel(0, 0, 2, 1));

        categoryBox.addActionListener(e -> toppingBox.setModel(
                new DefaultComboBoxModel<>(PizzaMenu.toppingNames[categoryBox.getSelectedIndex()])));

        Object[] message = {"Category:", categoryBox, "Topping:", toppingBox, "Extras:", extras};
        int option = JOptionPane.showConfirmDialog(this, message, "Add Topping",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        String name = (String) toppingBox.getSelectedItem();
        for (ToppingSelection selection : pizza.getToppings()) {
            if (selection.getName().equals(name)) {
                JOptionPane.showMessageDialog(this, name + " is already on your pizza.");
                return;
            }
        }

        Topping topping = new Topping(name, categoryBox.getSelectedIndex());
        pizza.getToppings().add(new ToppingSelection(topping, (Integer) extras.getValue()));
        refresh();
    }

    private void removeTopping() {
        // Index 0 in the list is the crust line, so toppings start at 1
        int index = toppingList.getSelectedIndex();
        if (index < 1) {
            JOptionPane.showMessageDialog(this, "Select a topping to remove.");
            return;
        }
        pizza.getToppings().remove(index - 1);
        refresh();
    }

    // Returns null if the user cancelled
    public Pizza getResult() {
        return result;
    }
}
