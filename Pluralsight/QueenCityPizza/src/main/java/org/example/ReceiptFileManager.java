package org.example;

import java.io.*;
import java.util.List;

public class ReceiptFileManager {

    private static final String receiptFile = "src/main/resources/receipts.csv";

    public static int getNextOrderNumber() {
        int count = 0;

        try {
            FileReader fileReader = new FileReader(receiptFile);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            bufferedReader.readLine();
            while (bufferedReader.readLine() !=null) {
                count++;
            }

            bufferedReader.close();
        } catch (IOException ex) {
            System.out.println("Could not read file. Check the file and try again.");
        }
        return count + 1;
    }

    public static boolean writeOrder(Order order) {
        int orderNumber = getNextOrderNumber();

        String details = "";
        List<OrderItem> items = order.getItems();

        for (int i = 0; i < items.size(); i++) {
            OrderItem item = items.get(i);

            if (i > 0) {
                details = details + " ; ";
            }
            details = details + item.getName();

            for (String detail : item.getDetails()) {
                details = details + " [" + detail + "]";
            }
        }

        String line = String.format("%d|%.2f|%s", orderNumber, order.getTotal(), details);

        try {
            FileWriter fileWriter = new FileWriter(receiptFile, true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            bufferedWriter.write(line);
            bufferedWriter.newLine();
            bufferedWriter.close();

            System.out.println("\nThank you! Your receipt was saved to " + receiptFile);
            return true;
        } catch (IOException ex) {
            System.out.println("Could not write to the file.");
            return false;
        }
    }
}
