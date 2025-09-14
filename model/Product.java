package model;

public class Product {

    private String id;
    private String name;
    private double price;
    private int quantity;

    public Product(String id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    // Getters & Setters

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Ten: %s | Gia: %.2f | So luong: %d", id, name, price, quantity);
    }

    public String toDataString() {
        return id + "," + name + "," + price + "," + quantity;
    }

    public static Product fromDataString(String line) {
        String[] parts = line.split(",");
        return new Product(parts[0], parts[1], Double.parseDouble(parts[2]), Integer.parseInt(parts[3]));
    }
}
