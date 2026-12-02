package org.example;

import java.util.List;

public class Pizza {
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

}
