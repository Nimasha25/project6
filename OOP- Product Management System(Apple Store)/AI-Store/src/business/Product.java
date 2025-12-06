package business;

public class Product {
    private String ProductName;
     private String CategoryList;
private String StockDetails;
    private double Price; 
    
    public Product() {
    }

    public Product(double Price, String StockDetails, String CategoryList, String ProductName) {
        this.Price = Price;
        this.StockDetails = StockDetails;
        this.CategoryList = CategoryList;
        this.ProductName = ProductName;
      
    }

    public Product(String Name, String Category, String Stock, Double Price) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public double getPrice() {
        return Price;
    }
    
    public void setPrice(double Price) {
        this.Price = Price;
    }
    
    public String getStockDetails() {
        return StockDetails;
    }

    public void setStockDetails(String StockDetails) {
        this.StockDetails = StockDetails;
    }

    public String getCategoryList() {
        return CategoryList;
    }

    public void setCategoryList(String CategoryList) {
        this.CategoryList = CategoryList;
    }

    public String getProductName() {
        return ProductName;
    }

    public void setProductName(String ProductName) {
        this.ProductName = ProductName;
    }

    public int getstock() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
   
    
}
