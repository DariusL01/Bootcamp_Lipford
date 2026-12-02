package org.example;

public class ToppingSelection {
    private Topping topping;
    private int extras;

    public ToppingSelection(Topping topping, int extras) {
        this.topping = topping;
        this.extras = extras;
    }

    public Topping getTopping() {
        return topping;
    }

    public int getExtras() {
        return extras;
    }

    public String getName() {
        return topping.getName();
    }

    public int getCategory() {
        return topping.getCategory();
    }

    public double getPrice(int size) {
        int category = topping.getCategory();
        return PizzaMenu.toppingPrices[category][size] + extras * PizzaMenu.extraPrices[category][size];
    }

    public String getDescription() {
        String text = topping.getName();
        if (extras > 0) {
            text = text + " (+" + extras + " extra)";
        }
        return text;
    }
}
