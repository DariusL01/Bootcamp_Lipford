package org.example;

import java.io.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ReceiptFileManager {

    private static final String RECEIPT_FOLDER = "receipts";

    public static boolean writeOrder(Order order) {
        DateTimeFormatter fileFormat = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        DateTimeFormatter displayFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        File folder = new File(RECEIPT_FOLDER);
        folder.mkdirs();

        File file = new File(folder, order.getOrderTime().format(fileFormat) + ".txt");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("Queen City Pizza Receipt");
            writer.newLine();
            writer.write("Order time: " + order.getOrderTime().format(displayFormat));
            writer.newLine();
            writer.write("-----------------------------------------");
            writer.newLine();

            List<OrderItem> items = order.getItems();
            for (int i = 0; i < items.size(); i++) {
                OrderItem item = items.get(i);
                writer.write(String.format("%d. %-30s $%.2f", i + 1, item.getName(), item.getPrice()));
                writer.newLine();

                for (String detail : item.getDetails()) {
                    writer.write("     " + detail);
                    writer.newLine();
                }
            }

            writer.write("-----------------------------------------");
            writer.newLine();
            writer.write(String.format("TOTAL: $%.2f", order.getTotal()));
            writer.newLine();

            System.out.println("\nReceipt saved to: " + file.getAbsolutePath());
            return true;
        } catch (IOException ex) {
            System.out.println("Could not write the receipt: " + ex.getMessage());
            return false;
        }
    }
}
