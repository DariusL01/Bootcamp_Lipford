Queen City Pizza README

A point-of-sale (POS) application for a custom pizza shop, themed around the Charlotte Hornets. Customers can build fully custom pizzas, choose signature pizzas, add drinks and sides, review their order, and get a receipt file saved for every completed order.

Built in Java with an object-oriented design and a Swing GUI. A console version of the interface is also included.

Main Features

- **Custom pizzas**
  - 3 sizes: Personal (8"), Medium (12"), Large (16")
  - 4 crusts: Thin, Regular, Thick, Cauliflower
  - Optional stuffed crust
  - Toppings grouped by category: Meat, Cheese, Regular Toppings, Sauces, and Sides
  - Extra portions of any topping (premium meats and cheeses cost extra)
- **Signature pizzas** (Margherita and Veggie) that act as templates. In the console version, toppings can be added or removed.
- **Drinks** in 3 sizes with multiple flavors
- **Sides** such as garlic knots
- **Order screen** that lists items in the order they were added, with a running total
- **Checkout** that shows full order details and total price, then Confirm or Cancel
- **Receipts**: each confirmed order is saved to its own file in the `receipts` folder, named by order date and time (`yyyyMMdd-HHmmss.txt`, e.g. `20230329-121523.txt`)


How to Run

Steps:

1. Clone the repository:
   ```
   git clone https://github.com/<your-username>/<your-repo-name>.git
   ```
2. Open the project folder in IntelliJ IDEA and let it load the Maven project.
3. Open `src/main/java/org/example/Main.java`.
4. Click the green **Run** button next to `main`.
5. The Queen City Pizza window opens. Click **New Order** to begin.

## How to Use

1. **Home screen**: choose **New Order** or **Exit**.
2. **Order screen**: add pizzas, signature pizzas, drinks, or sides. The order list updates after each addition.
3. **Add Pizza**: pick crust, size, stuffed crust, and toppings (with extras) in the pizza dialog.
4. **Checkout**: review every item and the total, then **Confirm** (saves the receipt) or **Cancel**.
5. **Cancel Order** deletes the order and returns to the home screen.

