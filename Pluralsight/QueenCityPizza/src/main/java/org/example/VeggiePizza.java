package org.example;

public class VeggiePizza extends SignaturePizza {
    public VeggiePizza(int size) {
        super("Veggie", size, "Regular",
                new String[]{"Bell Peppers", "Spinach", "Olives", "Onions", "Marinara", "Mozzarella"});
    }
}