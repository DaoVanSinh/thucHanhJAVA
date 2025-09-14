package manager;

import java.util.ArrayList;
import java.util.Scanner;
import model.Product;

public class ProductManager {

    private ArrayList<Product> products = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void addProduct() {
        System.out.print("Nhap ma san pham: ");
        String id = scanner.nextLine();
        System.out.print("Nhap ten san pham: ");
        String name = scanner.nextLine();
        System.out.print("Nhap gia: ");
        double price = Double.parseDouble(scanner.nextLine());
        System.out.print("Nhap so luong: ");
        int quantity = Integer.parseInt(scanner.nextLine());

        Product product = new Product(id, name, price, quantity);
        products.add(product);
        System.out.println("Da them san pham.");
    }

    public void showProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sach trong.");
            return;
        }
        for (Product p : products) {
            System.out.println(p);
        }
    }

    public void findByName() {
        System.out.print("Nhap ten can tim: ");
        String name = scanner.nextLine().toLowerCase();
        boolean found = false;
        for (Product p : products) {
            if (p.getName().toLowerCase().contains(name)) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay san pham.");
        }
    }

    public void deleteById() {
        System.out.print("Nhap san pham can xoa: ");
        String id = scanner.nextLine();
        Product toRemove = null;
        for (Product p : products) {
            if (p.getId().equals(id)) {
                toRemove = p;
                break;
            }
        }
        if (toRemove != null) {
            products.remove(toRemove);
            System.out.println("Da xoa san pham.");
        } else {
            System.out.println("Khong tim thay san pham.");
        }
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public void setProducts(ArrayList<Product> list) {
        this.products = list;
    }
}
