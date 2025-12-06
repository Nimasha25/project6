package business;

import java.util.ArrayList;
import java.util.List;

public class Cashier {
    private int CashierID;
    private String username;
    private String password;
    
    public Cashier() {
    }

    public Cashier(int CashierID, String username, String password) {
        this.CashierID = CashierID;
        this.username = username;
        this.password = password;
    }

    public int getCashierID() {
        return CashierID;
    }

    public void setCashierID(int CashierID) {
        this.CashierID = CashierID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // View all products
    public void viewAllProducts() {
        List<Product> products = getAllProducts();
        for (Product product : products) {
System.out.println(product.getPrice() + " - " + product.getStockDetails() + " - " + product.getCategoryList()+""+product.getProductName());
        }
    }

    // Search stock details of different products
    public void searchStockDetailsOfProducts() {
        System.out.println("Stock details of different products:");
        System.out.println("iPhone: " + getProductStock("iPhone "));
        System.out.println("Apple Watch: " + getProductStock("Apple Watch"));
        System.out.println("iPad: " + getProductStock("iPad"));
        System.out.println("Air Pods: " + getProductStock("Air Pods"));
        System.out.println("Mac: " + getProductStock("Mac book"));
    }

    // Dummy methods to simulate product and stock data (replace with actual data or database operations)
    private List<Product> getAllProducts() {
        List<Product> Products = new ArrayList<>();
        // Add some sample products (you can replace these with your actual data)
        return Products;
    }

    private int getProductStock(String productName) {
        // Dummy implementation to simulate stock retrieval (replace with actual data or database operations)
        // Assume stock is obtained from some inventory system
        if (productName.equalsIgnoreCase("iPhone")) {
            return 50;
        } else if (productName.equalsIgnoreCase("Apple Watch")) {
            return 30;
        } else if (productName.equalsIgnoreCase("iPad")) {
            return 20;
        } else if (productName.equalsIgnoreCase("Air Pods")) {
            return 100;
        } else if (productName.equalsIgnoreCase("Mac")) {
            return 10;
        }
        return 0; // Return 0 if the product is not found
    }
}
