package org.example;

import java.util.ArrayList;
import java.util.List;

public class MainSide implements OrderItem {
    private String name;

    public MainSide(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return PizzaMenu.sidePrice;
    }

    @Override
    public List<String> getDetails() {
        return new ArrayList<>();
    }
}
