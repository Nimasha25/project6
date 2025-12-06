package data;
import java.util.ArrayList;
import business.Category;

public class CategoryDB {

    private ArrayList<Category> cList;
            
    public CategoryDB () {
        cList=new ArrayList<>();
    }
    
    public boolean add(Category c){
        return cList.add(c);       
    }
    
    public Category get(String cCategoryList){
        for(Category c:cList){
            if(c.getCategoryList()==cCategoryList){
                return c;
            }
        }
        return null;
    }
   
    public ArrayList<Category> getAll(){
        return cList;
    }
}