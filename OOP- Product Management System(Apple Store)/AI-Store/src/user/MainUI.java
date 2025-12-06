package user;
import business.Product;
import business.Cashier;
import business.Manager;
import business.Category;
import data.ProductDB;
import java.util.ArrayList;
import java.util.Scanner;

public class MainUI {
    public static void main(String[] args) {
        ProductDB pDB = new ProductDB();

        // Adding sample Products to the system
        Product p1 = new Product(100000, "Available stock is 50", "Smart Phone", "iPhone 12");
        Product p2 = new Product(120000, "Available stock is 30", "Smart Watch", "Apple Watch");
        Product p3 = new Product(230000, "Available stock is 12", "Tablets", "iPad");
        Product p4 = new Product(40000, "Available stock is 20", "Earphones", "Air Pods");
        Product p5 = new Product(250000, "Available stock is 11", "Laptops", "Mac Book");

        pDB.add(p1);
        pDB.add(p2);
        pDB.add(p3);
        pDB.add(p4);
        pDB.add(p5);

        // Adding categories to the system
        Category c1 = new Category("i phone", "Smart Phone");
        Category c2 = new Category("Apple Watch", "Smart Watch");
        Category c3 = new Category("i Pad", "Tablets");
        Category c4 = new Category("Air Pods", "Earphones");
        Category c5 = new Category("Mac Book", "Laptops");

        System.out.println(c1.getCategoryName() + " " + c1.getCategoryList());

        Product p = pDB.get(3000);
        System.out.println(p.getPrice() + " " + p.getStockDetails() + " " + p.getCategoryList() + " " + p.getProductName());

        ArrayList<Product> pList = pDB.getAll();
        for (Product cm : pList) {
            System.out.println(cm.getPrice() + " " + cm.getStockDetails() + " " + cm.getCategoryList() + " " + cm.getProductName());
        }

        // Creating cashier and manager
        Cashier cashier = new Cashier(1, "CICBT", "C1234");
        Manager manager = new Manager(1111, "MICBT", "M1234", "Nimasha");

        // Adding more sample products to the system
        Product p6 = new Product(200000, "Available stock is 5", "Smart Phone", "iPhone 12 pro");
        Product p7 = new Product(40000, "Available stock is 15", "Smart Watch", "apple i series 2");
        Product p8 = new Product(260000, "Available stock is 5", "Laptops", "macbook i7");

        pDB.add(p6);
        pDB.add(p7);
        pDB.add(p8);

        // Cashier view all products
        System.out.println("Cashier View All Products:");
        cashierViewAllProducts(pDB);

        // Cashier search for products based on search criteria
        System.out.println("Enter search criteria:");
        Scanner scanner = new Scanner(System.in);
        String searchCriteria = scanner.nextLine();
        System.out.println("Cashier Search Results:");
        cashierSearchProducts(pDB, searchCriteria);
    }

    private static void cashierViewAllProducts(ProductDB productDB) {
        ArrayList<Product> productList = productDB.getAll();
        for (Product product : productList) {
            System.out.println(product.getPrice() + " " + product.getStockDetails() + " " + product.getCategoryList() + " " + product.getProductName());
        }
    }

    private static void cashierSearchProducts(ProductDB productDB, String searchCriteria) {
        ArrayList<Product> searchResults = productDB.SearchProducts(searchCriteria);
        if (searchResults.isEmpty()) {
            System.out.println("No products found for the search criteria: " + searchCriteria);
        } else {
            for (Product product : searchResults) {
                System.out.println(product.getPrice() + " " + product.getStockDetails() + " " + product.getCategoryList() + " " + product.getProductName());
            }
        }
    }
}
