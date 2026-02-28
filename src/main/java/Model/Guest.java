package Model;

public class Guest extends User {
    public Guest(String password, String username) {
        super(password, username);
        this.deleteUser();
        this.username = "guest";
    }
}
