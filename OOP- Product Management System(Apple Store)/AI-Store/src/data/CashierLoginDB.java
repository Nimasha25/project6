package data;

import business.Cashier;

public class CashierLoginDB {
    private String username;
    private String password;

    public CashierLoginDB(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean userVerification(String u, String p) {
        return "CICBT".equals(u) && "C1234".equals(p);
    }

    public boolean userVerification2(String user, String user2) {
        return "CICBT".equals(user) && "C1234".equals(user2);
    }
}
