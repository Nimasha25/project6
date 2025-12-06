package business;

public class Category {
    private String CategoryName;
    private String CategoryList;
    
    public Category() {
    }

    public Category( String CategoryName, String CategoryList) {
        this.CategoryName =CategoryName;
        this.CategoryList = CategoryList;
      
    }

    public String getCategoryName() {
        return CategoryName;
    }

    public void setCategoryName(String CategoryName) {
        this.CategoryName = CategoryName;
    }
   
    public String getCategoryList() {
        return CategoryList;
    }

    public void setCategoryList(String CategoryList) {
        this.CategoryList = CategoryList;
    }
   
}
