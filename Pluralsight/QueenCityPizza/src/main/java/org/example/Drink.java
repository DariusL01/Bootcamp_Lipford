package org.example;

import java.util.ArrayList;
import java.util.List;

public class Drink implements OrderItem {
    private int size;
    private String flavor;

    public Drink(int size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public int getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    @Override
    public String getName() {
        return PizzaMenu.drinkSizeNames[size] + " " + flavor;
    }

    @Override
    public double getPrice() {
        return PizzaMenu.drinkPrices[size];
    }

    @Override
    public List<String> getDetails() {
        return new ArrayList<>();
    }
}
