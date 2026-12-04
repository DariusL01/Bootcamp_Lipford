package org.example;

import java.util.ArrayList;
import java.util.List;

public abstract class SignaturePizza extends Pizza {
    private String signatureName;

    public SignaturePizza(String signatureName, int size, String crust, String[] toppingNames) {
        super(size, crust, buildToppings(toppingNames), 0);
        this.signatureName = signatureName;
    }

    // Looks up each topping's category by name so you don't hard-code indexes
    private static List<ToppingSelection> buildToppings(String[] names) {
        List<ToppingSelection> list = new ArrayList<>();
        for (String name : names) {
            for (int c = 0; c < PizzaMenu.toppingNames.length; c++) {
                for (String menuName : PizzaMenu.toppingNames[c]) {
                    if (menuName.equals(name)) {
                        list.add(new ToppingSelection(new Topping(name, c), 0));
                    }
                }
            }
        }
        return list;
    }

    @Override
    public String getName() {
        return signatureName + " - " + PizzaMenu.sizeNames[getSize()];
    }
}