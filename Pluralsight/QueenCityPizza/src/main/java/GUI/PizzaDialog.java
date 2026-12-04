package GUI;

import org.example.Pizza;
import org.example.PizzaMenu;
import org.example.Topping;
import org.example.ToppingSelection;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PizzaDialog extends JDialog {

    private Pizza result;
    private JComboBox<String> crustBox;
    private JComboBox<String> sizeBox;
    private JComboBox<String> specialBox;
    private List<Topping> toppingList = new ArrayList<>();
    private List<JCheckBox> checkBoxes = new ArrayList<>();
    private List<JSpinner> spinners = new ArrayList<>();

    public PizzaDialog(JFrame parent) {
        super(parent, "Build Your Pizza", true);
        setLayout(new BorderLayout());
        getContentPane().setBackground(HornetsTheme.LIGHT);

        // Top: crust / size / special
        crustBox = new JComboBox<>(PizzaMenu.crusts);
        sizeBox = new JComboBox<>(PizzaMenu.sizeNames);
        specialBox = new JComboBox<>(PizzaMenu.special);

        JPanel top = new JPanel(new GridLayout(3, 2, 8, 8));
        top.setBackground(HornetsTheme.LIGHT);
        top.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        top.add(new JLabel("Crust:"));
        top.add(crustBox);
        top.add(new JLabel("Size:"));
        top.add(sizeBox);
        top.add(new JLabel("Stuffed crust?"));
        top.add(specialBox);
        add(top, BorderLayout.NORTH);

        // Center: one tab per topping category
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(HornetsTheme.BUTTON_FONT);

        for (int c = 0; c < PizzaMenu.category.length; c++) {
            JPanel panel = new JPanel(new GridLayout(0, 2, 6, 6));
            panel.setBackground(Color.WHITE);
            panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            for (String name : PizzaMenu.toppingNames[c]) {
                JCheckBox box = new JCheckBox(name);
                box.setBackground(Color.WHITE);
                JSpinner spinner = new JSpinner(new SpinnerNumberModel(0, 0, 2, 1));

                JPanel extraPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
                extraPanel.setBackground(Color.WHITE);
                extraPanel.add(new JLabel("Extras:"));
                extraPanel.add(spinner);

                panel.add(box);
                panel.add(extraPanel);

                toppingList.add(new Topping(name, c));
                checkBoxes.add(box);
                spinners.add(spinner);
            }
            tabs.addTab(PizzaMenu.category[c], new JScrollPane(panel));
        }
        add(tabs, BorderLayout.CENTER);

        // Bottom: buttons
        JButton ok = HornetsTheme.createButton("Add Pizza", HornetsTheme.TEAL);
        JButton cancel = HornetsTheme.createButton("Cancel", HornetsTheme.ORANGE);
        ok.addActionListener(e -> buildPizza());
        cancel.addActionListener(e -> dispose());

        JPanel bottom = new JPanel();
        bottom.setBackground(HornetsTheme.PURPLE);
        bottom.add(ok);
        bottom.add(cancel);
        add(bottom, BorderLayout.SOUTH);

        setSize(650, 500);
        setLocationRelativeTo(parent);
    }

    private void buildPizza() {
        List<ToppingSelection> selections = new ArrayList<>();
        for (int i = 0; i < toppingList.size(); i++) {
            if (checkBoxes.get(i).isSelected()) {
                int extras = (Integer) spinners.get(i).getValue();
                selections.add(new ToppingSelection(toppingList.get(i), extras));
            }
        }
        result = new Pizza(sizeBox.getSelectedIndex(),
                (String) crustBox.getSelectedItem(),
                selections,
                specialBox.getSelectedIndex());
        dispose();
    }

    // Returns null if the user cancelled
    public Pizza getResult() {
        return result;
    }
}