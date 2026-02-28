package Controller;

import Model.User;

public class UserController {
    public static UserController instance = null;

    public static UserController getInstance() {
        if (instance == null)
            return new UserController();
        return instance;
    }

    public void registerUser(User newUser) {
    }
}
