package data;

import business.Manager;

public class ManagerLoginDB {
    
    String username;
    String password;
public ManagerLoginDB(String username, String password) {
        this.username = username;
        this.password = password;
       
    }
    public boolean userVerification(Manager user) {

        if (user.getUsername() == "MICBT" && user.getPassword() == "M1234") {
            return true;
        } else {
            return false;
        }

    }
    
    public boolean userVerification2(String user, String user2) {

        if (user == "MICBT" && user2 == "M1234") {
            return true;
        } else {
            return false;
        }

    }

}