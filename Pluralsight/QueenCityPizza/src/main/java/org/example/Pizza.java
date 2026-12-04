package org.example;

import java.util.ArrayList;
import java.util.List;

public class Pizza implements OrderItem {
    private int size;
    private String crust;
    private List<ToppingSelection> toppings;
    private int special;

    public Pizza(int size, String crust, List<ToppingSelection> toppings, int special) {
        this.size = size;
        this.crust = crust;
        this.toppings = toppings;
        this.special = special;
    }

    public int getSize() {
        return size;
    }

    public String getCrust() {
        return crust;
    }

    public List<ToppingSelection> getToppings() {
        return toppings;
    }

    public int getSpecial() {
        return special;
    }

    public void setSize(int size) {
        this.size = size;
    }

    @Override
    public String getName() {
        return PizzaMenu.sizeNames[size] + " Pizza";
    }

    @Override
    public double getPrice() {
        double total = PizzaMenu.pizzaPrices[size];

        for (ToppingSelection selection : toppings) {
            total += selection.getPrice(size);
        }

        total += PizzaMenu.specialPrices[special][size];
        return total;
    }

    @Override
    public List<String> getDetails() {
        List<String> details = new ArrayList<>();

        details.add("Crust: " + crust);

        if (special > 0) {
            details.add("Special: " + PizzaMenu.special[special]);
        }

        for (ToppingSelection selection : toppings) {
            details.add(selection.getDescription());
        }

        return details;
    }
}

