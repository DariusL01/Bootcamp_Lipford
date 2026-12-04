package org.example;

public class MeatLoversPizza extends SignaturePizza {
    public MeatLoversPizza(int size) {
        super("Meat Lovers", size, "Regular",
                new String[]{"Pepperoni", "Sausage", "Bacon", "Ham", "Mozzarella", "Marinara"});
    }
}