package org.example;

import java.util.List;

public interface OrderItem {
    String getName();

    double getPrice();

    List<String> getDetails();
}
