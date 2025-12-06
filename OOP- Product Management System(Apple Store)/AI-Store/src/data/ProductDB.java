
package data;
import java.util.ArrayList;
import business.Product;

public class ProductDB {
    private String ProductName;
     private String CategoryList;
private String StockDetails;
    private double Price;   
    
    
    private ArrayList<Product> pList;
            
    public ProductDB() {
        pList=new ArrayList<>();
    }
    
    public boolean add(Product p){
        return pList.add(p);       
    }
    
    public Product get(double pPrice){
        for(Product p:pList){
            if(p.getPrice()==pPrice){
                return p;
            }
        }
        return null;
    }
    
    public ArrayList<Product> getAll(){
        return pList;
    }

    public Product get(String Name) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public ArrayList<Product> SearchProducts(String searchCriteria) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

