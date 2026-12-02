package org.example;

public class Topping {
    private String name;
    private int category;

    public Topping(String name, int category) {
        this.name = name;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public int getCategory() {
        return category;
    }
}
