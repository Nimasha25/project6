package business;

import java.util.ArrayList;
import java.util.List;

public class Manager {
    private int ManagerID;
    private String username;
    private String password;
    private String ManagerName;
    private List<User> users; // Changed variable name to 'users'

    private List<Product> allProducts; // Added a list to store all products

    public Manager() {
        users = new ArrayList<>();
        allProducts = new ArrayList<>(); // Initialize the list for all products
    }

    public Manager(int ManagerID, String username, String password, String ManagerName) {
        this.ManagerID = ManagerID;
        this.username = username;
        this.password = password;
        this.ManagerName = ManagerName;
        users = new ArrayList<>();
        allProducts = new ArrayList<>(); // Initialize the list for all products
    }

    public int getManagerID() {
        return ManagerID;
    }

    public void setManagerID(int ManagerID) {
        this.ManagerID = ManagerID;
    }

    public String getManagerName() {
        return ManagerName;
    }

    public void setManagerName(String ManagerName) {
        this.ManagerName = ManagerName;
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

    // Create a new account with different account types (e.g., Cashier)
    public void createAccount(int UserID, String username, String password, String accountType) {
        User account = new User(UserID, username, password, accountType);
        users.add(account); // Changed variable name to 'users'
    }

    // Add new products for different ranges and categories
    public void addNewProduct(double Price, String StockDetails, String CategoryList, String ProductName) {
        Product newProduct = new Product(Price, StockDetails, CategoryList, ProductName);
        allProducts.add(newProduct); // Add the new product to the list of all products
    }

    // Method to view all products
    public void viewAllProducts() {
        for (Product product : allProducts) {
            System.out.println(product.getPrice() + " - " + product.getStockDetails() + " - " +
                    product.getCategoryList() + " " + product.getProductName());
        }
    }

    // Method to search for products based on name
    public void searchProductsByName(String name) {
        List<Product> matchingProducts = new ArrayList<>();
        for (Product product : allProducts) {
            if (product.getProductName().equalsIgnoreCase(name)) {
                matchingProducts.add(product);
            }
        }
        if (matchingProducts.isEmpty()) {
            System.out.println("No products found with the given name: " + name);
        } else {
            for (Product product : matchingProducts) {
                System.out.println(product.getPrice() + " - " + product.getStockDetails() + " - " +
                        product.getCategoryList() + " " + product.getProductName());
            }
        }
    }
}
