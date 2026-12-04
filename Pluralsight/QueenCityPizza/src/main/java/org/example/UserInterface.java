package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface {

    private Scanner scanner;

    public UserInterface() {
        scanner = new Scanner(System.in);
    }

    public void display() {

        boolean running = true;

        while (running) {
            System.out.println("\n***** Welcome to Queen City Pizza! *****");
            System.out.println("1) New Order");
            System.out.println("0) Exit Menu");

            int choice = readNumber("Selection Option: ", 0, 1);

            switch (choice) {

                case 1:
                    processNewOrderRequest();
                    break;

                case 0:
                    running = false;
                    System.out.println("Thank for visiting Queen City Pizza. Come again!");
                    break;
            }
        }
    }

    public void processNewOrderRequest() {

        Order order = new Order();
        boolean ordering = true;

        while (ordering) {

            System.out.println("\n---------- CURRENT ORDER ----------");
            displayOrder(order);

            System.out.println("\nOrder Screen");
            System.out.println("1) Add Item");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Main Side");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");

            int choice = readNumber("Select Option: ", 0, 4);

            switch (choice) {

                case 1:
                    order.addItem(processAddPizzaRequest());
                    break;

                case 2:
                    order.addItem(processAddDrinkRequest());
                    break;

                case 3:
                    order.addItem(processAddSideRequest());
                    break;

                case 4:
                    if (processCheckoutRequest(order)) {
                        ordering = false;
                    }
                    break;

                case 0:
                    System.out.println("\nOrder canceled.");
                    ordering = false;
                    break;
            }
        }
    }

    public Pizza processAddPizzaRequest() {
        System.out.println("\nPizza Type");
        System.out.println("1) Build your own");
        System.out.println("2) Signature pizza");

        int type = readNumber("Select Option: ", 1, 2);

        if (type == 2) {
            return processSignaturePizzaRequest();
        }
        return processCustomPizzaRequest();
    }

    private Pizza processSignaturePizzaRequest() {
        System.out.println("\nSelect a signature pizza:");
        for (int i = 0; i < SignaturePizzaFactory.NAMES.length; i++) {
            System.out.println((i + 1) + ") " + SignaturePizzaFactory.NAMES[i]);
        }
        int choice = readNumber("Signature: ", 1, SignaturePizzaFactory.NAMES.length) - 1;

        System.out.println("\nSelect your pizza size:");
        for (int i = 0; i < PizzaMenu.sizeNames.length; i++) {
            System.out.printf("%d) %s - $%.2f%n", i + 1, PizzaMenu.sizeNames[i], PizzaMenu.pizzaPrices[i]);
        }
        int size = readNumber("Size: ", 1, PizzaMenu.sizeNames.length) - 1;

        SignaturePizza pizza = SignaturePizzaFactory.create(choice, size);
        customizePizza(pizza);
        return pizza;
    }

    private void customizePizza(Pizza pizza) {
        boolean customizing = true;

        while (customizing) {
            System.out.println("\n--- " + pizza.getName() + " ---");
            for (String detail : pizza.getDetails()) {
                System.out.println("  " + detail);
            }
            System.out.printf("  Price: $%.2f%n", pizza.getPrice());

            System.out.println("\nCustomize your pizza:");
            System.out.println("1) Add a topping");
            System.out.println("2) Remove a topping");
            System.out.println("0) Done");

            int choice = readNumber("Select Option: ", 0, 2);

            switch (choice) {
                case 1:
                    System.out.println("\nWhich category?");
                    for (int i = 0; i < PizzaMenu.category.length; i++) {
                        System.out.println((i + 1) + ") " + PizzaMenu.category[i]);
                    }
                    int category = readNumber("Category: ", 1, PizzaMenu.category.length) - 1;
                    processToppingCategory(category, pizza.getSize(), pizza.getToppings());
                    break;

                case 2:
                    List<ToppingSelection> toppings = pizza.getToppings();
                    if (toppings.isEmpty()) {
                        System.out.println("There are no toppings to remove.");
                        break;
                    }
                    System.out.println("\nWhich topping do you want to remove?");
                    for (int i = 0; i < toppings.size(); i++) {
                        System.out.println((i + 1) + ") " + toppings.get(i).getDescription());
                    }
                    System.out.println("0) Cancel");
                    int removeChoice = readNumber("Remove: ", 0, toppings.size());
                    if (removeChoice > 0) {
                        toppings.remove(removeChoice - 1);
                    }
                    break;

                case 0:
                    customizing = false;
                    break;
            }
        }
    }

    public Pizza processCustomPizzaRequest() {

        System.out.println("\nSelect your type of crust:");
        for (int i = 0; i < PizzaMenu.crusts.length; i++) {
            System.out.println((i + 1) + ") " + PizzaMenu.crusts[i]);
        }
        int crustChoice = readNumber("Crust: ", 1, PizzaMenu.crusts.length);
        String crust = PizzaMenu.crusts[crustChoice - 1];

        System.out.println("\nSelect your pizza size:");
        for (int i = 0; i < PizzaMenu.sizeNames.length; i++) {
            System.out.printf("%d) %s - $%.2f%n", i + 1, PizzaMenu.sizeNames[i], PizzaMenu.pizzaPrices[i]);
        }
        int size = readNumber("\nSize: ", 1, PizzaMenu.sizeNames.length) - 1;

        List<ToppingSelection> toppings = new ArrayList<>();

        for (int c = 0; c < PizzaMenu.category.length; c++) {
            processToppingCategory(c, size, toppings);
        }

        System.out.println("\nWould you like your pizza specialized?");
        for (int i = 0; i < PizzaMenu.special.length; i++) {
            System.out.printf("%d) %s (+$%.2f)%n", i + 1, PizzaMenu.special [i], PizzaMenu.specialPrices[i][size]);
        }
        int special = readNumber("Special: ", 1, PizzaMenu.special.length) - 1;

        return new Pizza(size, crust, toppings, special);
    }

    private void processToppingCategory(int category, int size, List<ToppingSelection> toppings) {

        String[] names = PizzaMenu.toppingNames[category];
        boolean adding = true;

        while (adding) {

            System.out.println("\n" + PizzaMenu.category[category] + ":");

            String priceText = "included";
            if (PizzaMenu.toppingPrices[category][size] > 0) {
                priceText = String.format("$%.2f", PizzaMenu.toppingPrices[category][size]);
            }

            for (int i = 0; i < names.length; i++) {
                System.out.println((i + 1) + ") " + names[i] + " - " + priceText);
            }
            System.out.println("0) Done with this section");

            int choice = readNumber("Add a topping: ", 0, names.length);

            if (choice == 0) {
                adding = false;
            } else {
                String name = names[choice - 1];

                boolean alreadyAdded = false;
                for (ToppingSelection selection : toppings) {
                    if (selection.getName().equals(name)) {
                        alreadyAdded = true;
                    }
                }

                if (alreadyAdded) {
                    System.out.println(name + " is already on your pizza.");
                } else {
                    double extraPrice = PizzaMenu.extraPrices[category][size];

                    System.out.println("\nExtra " + name + "?");
                    System.out.println("0) No Extra");
                    System.out.printf("1) 1 extra portion (+$%.2f)%n", extraPrice);
                    System.out.printf("2) 2 extra portions (+$%.2f)%n", extraPrice * 2);
                    int extras = readNumber("Extras: ", 0, 2);

                    Topping topping = new Topping(name, category);
                    toppings.add(new ToppingSelection(topping, extras));
                }
            }
        }
    }

    public Drink processAddDrinkRequest() {

        System.out.println("\nSelect your drink size:");
        for (int i = 0; i < PizzaMenu.drinkSizeNames.length; i++) {
            System.out.printf("%d) %s - $%.2f%n", i + 1, PizzaMenu.drinkSizeNames[i], PizzaMenu.drinkPrices[i]);
        }
        int size = readNumber("Size: ", 1, PizzaMenu.drinkSizeNames.length) - 1;

        System.out.println("\nSelect your flavor:");
        for (int i = 0; i < PizzaMenu.drinkFlavors.length; i++) {
            System.out.println((i + 1) + ") " + PizzaMenu.drinkFlavors[i]);
        }
        int flavorChoice = readNumber("Flavor: ", 1, PizzaMenu.drinkFlavors.length);

        return new Drink(size, PizzaMenu.drinkFlavors[flavorChoice - 1]);
    }

    public MainSide processAddSideRequest() {

        System.out.println("\nSelect your side:");
        for (int i = 0; i < PizzaMenu.mainSides.length; i++) {
            System.out.printf("%d) %s - $%.2f%n", i + 1, PizzaMenu.mainSides[i], PizzaMenu.sidePrice);
        }
        int choice = readNumber("Side: ", 1, PizzaMenu.mainSides.length);

        return new MainSide(PizzaMenu.mainSides[choice - 1]);
    }

    public boolean processCheckoutRequest(Order order) {

        if (order.getItems().size() == 0) {
            System.out.println("\nYour order is empty. Please add a pizza, a drink, or a side before checking out.");
            return false;
        }

        System.out.println("\n========== ORDER DETAILS ==========");
        displayOrder(order);

        System.out.println("\nCheckout");
        System.out.println("1) Confirm");
        System.out.println("0) Cancel");

        int choice = readNumber("Select Option: ", 0, 1);

        if (choice == 1) {
            return ReceiptFileManager.writeOrder(order);
        } else {
            System.out.println("\nOrder Canceled.");
            return true;
        }
    }

    private void displayOrder(Order order) {

        List<OrderItem> items = order.getItems();

        if (items.size() == 0) {
            System.out.println("(No items yet)");
        }

        for (int i = 0; i < items.size(); i++) {
            OrderItem item = items.get(i);

            System.out.printf("%2d. %-42s $%7.2f%n", i + 1, item.getName(), item.getPrice());

            for (String detail : item.getDetails()) {
                System.out.println("  " + detail);
            }
        }

        System.out.println("---------------------------------------------------");
        System.out.printf("%-46s $%7.2f%n", "TOTAL", order.getTotal());
    }

    private int readNumber(String message, int min, int max) {

        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();

            try {
                int number = Integer.parseInt(input.trim());

                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException ex) {

            }

            System.out.println("Please enter a number from " + min + " to " + max + ".");
        }
    }
}
