package model;

import java.time.LocalTime;

public class Medicine {
    private String name;
    private int quantity;
    private LocalTime time;

    public Medicine(String name, int quantity, LocalTime time) {
        this.name = name;
        this.quantity = quantity;
        this.time = time;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public LocalTime getTime() {
        return time;
    }

    public void takeDose() {
        if (quantity > 0) {
            quantity--;
        }
    }
}