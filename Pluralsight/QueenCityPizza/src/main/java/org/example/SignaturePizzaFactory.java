package org.example;

public class SignaturePizzaFactory {

    public static final String[] NAMES = {"Margherita", "Veggie", "Meat Lovers", "BBQ Chicken"};

    public static SignaturePizza create(int index, int size) {
        switch (index) {
            case 0:
                return new MargheritaPizza(size);
            case 1:
                return new VeggiePizza(size);
            case 2:
                return new MeatLoversPizza(size);
            case 3:
                return new BBQChickenPizza(size);
            default:
                throw new IllegalArgumentException("Unknown signature pizza: " + index);
        }
    }
}
