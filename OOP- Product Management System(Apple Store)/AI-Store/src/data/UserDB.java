package data;
import java.util.ArrayList;
import business.User;

public class UserDB {

    private ArrayList<User> uList;
    private String upassword;
            
    public UserDB() {
        uList=new ArrayList<>();
    }
    
    public boolean add(User u){
        return uList.add(u);       
    }
    
    public User get(String password){
        for(User u:uList){
            if(u.getpassword()==upassword){
                return u;
            }
        }
        return null;
    }
    
    public ArrayList<User> getAll(){
        return uList;
    }
}
