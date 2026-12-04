package org.example;

public class PizzaMenu {

    public static String[] sizeNames = {"Personal (8\")", "Medium (12\")", "Large (16\")"};
    public static double[] pizzaPrices = {8.50, 12.00, 16.50};

    public static String[] drinkSizeNames = {"Small", "Medium", "Large"};
    public static double[] drinkPrices = {2.00, 2.50, 3.00};
    public static String[] drinkFlavors = {"Cola", "Diet Cola", "Sprite", "Root Beer", "Sweet Tea", "Lemonade"};

    public static String[] mainSides = {"Garlic Knots", "Breadsticks", "Cheesy Bread", "Side Salad"};
    public static double sidePrice = 1.50;

    public static String[] crusts = {"Original Hand-Tossed", "Thin & Crispy", "Deep Dish", "Gluten-Free"};

    public static String[] special = {"No Special", "Stuffed Crust", "Garlic Butter Crust"};
    public static double[][] specialPrices = {
            {0.00, 0.00, 0.00},
            {1.00, 1.50, 2.00},
            {0.50, 0.75, 1.00}
    };

    public static String[] category = {
            "Meat (Premium)",
            "Premium Topping (Cheese)",
            "Other Toppings",
            "Condiments",
            "Sides"
    };

    public static String[][] toppingNames = {
            {"Pepperoni", "Italian Sausage", "Bacon", "Ham", "Grilled Chicken", "Beef"},
            {"Fresh Mozzarella", "Provolone", "Shaved Parmesan", "Ricotta", "Goat Cheese", "Feta"},
            {"Onions", "Bell Peppers", "Olives", "Jalapenos", "Pineapple", "Spinach", "Basil", "Diced Tomatoes", "Banana Peppers", "Anchovies", "Mushrooms"},
            {"Marinara", "Garlic Sauce", "BBQ", "Pesto", "Buffalo", "Alfredo Sauce", "Olive Oil"},
            {"Parmesan Packets", "Red Pepper Flakes"}
    };

    public static double[][] toppingPrices = {
            {1.00, 2.00, 3.00},
            {0.75, 1.50, 2.25},
            {0.00, 0.00, 0.00},
            {0.00, 0.00, 0.00},
            {0.00, 0.00, 0.00}
    };

    public static double[][] extraPrices = {
            {0.50, 1.00, 1.50},
            {0.30, 0.60, 0.90},
            {0.00, 0.00, 0.00},
            {0.00, 0.00, 0.00},
            {0.00, 0.00, 0.00}
    };
}
