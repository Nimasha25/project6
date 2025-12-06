package business;

public class User {
    private int UserID;
    private String username;
    private String password;
    private String userType;

    public User() {
    }

    public User(int UserID, String username, String password, String userType) {
        this.UserID = UserID;
        this.username = username;
        this.password = password;
        this.userType = userType;
    }

    public int getUserID() {
        return UserID;
    }

    public void setUserID(int UserID) {
        this.UserID = UserID;
    }

    public String getusername() {
        return username;
    }

    public void setusername(String username) {
        this.username = username;
    }

    public String getpassword() {
        return password;
    }

    public void setpassword(String password) {
        this.password = password;
    }
   public String getType() {
        return userType;
    }

    public void setuserType(String userType) {
        this.userType = userType;
    } 
    
    
}
