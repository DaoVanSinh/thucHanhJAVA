package util;

import java.io.*;
import java.util.ArrayList;
import model.Product;

public class FileUtil {

    public static void saveToFile(String filename, ArrayList<Product> list) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Product p : list) {
                writer.write(p.toDataString());
                writer.newLine();
            }
            System.out.println("Da ghi file thanh cong .");
        } catch (IOException e) {
            System.out.println("Loi ghi file: " + e.getMessage());
        }
    }

    public static ArrayList<Product> readFromFile(String filename) {
        ArrayList<Product> list = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                list.add(Product.fromDataString(line));
            }
            System.out.println("Da doc file thanh cong.");
        } catch (IOException e) {
            System.out.println("Loi doc file: " + e.getMessage());
        }
        return list;
    }
}
