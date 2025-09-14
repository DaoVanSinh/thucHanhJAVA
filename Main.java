
import java.util.Scanner;
import manager.ProductManager;
import util.FileUtil;

public class Main {

    private static final String FILE_NAME = "products.txt";

    public static void main(String[] args) {
        ProductManager manager = new ProductManager();
        Scanner scanner = new Scanner(System.in);
        int choice;

        // Đọc dữ liệu từ file khi bắt đầu
        manager.setProducts(FileUtil.readFromFile(FILE_NAME));

        do {
            System.out.println("\n===== QUAN LI SAN PHAM =====");
            System.out.println("1. THem san pham ");
            System.out.println("2. Hien thi san pham ");
            System.out.println("3. Tim kiem theo ten ");
            System.out.println("4. Xoa theo ma ");
            System.out.println("5. Ghi vao file");
            System.out.println("6. Thoat ");
            System.out.print("Chon ");
            choice = Integer.parseInt(scanner.nextLine());  // parseInt de chuyen String sang int

            switch (choice) {
                case 1 ->
                    manager.addProduct();
                case 2 ->
                    manager.showProducts();
                case 3 ->
                    manager.findByName();
                case 4 ->
                    manager.deleteById();
                case 5 ->
                    FileUtil.saveToFile(FILE_NAME, manager.getProducts());
                case 6 ->
                    System.out.println("Thoat chuong trinh.");
                default ->
                    System.out.println("Lua chon khong hop le.");
            }
        } while (choice != 6);
    }
}
