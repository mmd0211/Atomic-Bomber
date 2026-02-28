package Controller;

import View.ProfileMenu;

import static View.HelloMenu.stage;

public class MainController {
    public static void goToProfileMenu() {
        try {
            ProfileMenu.getInstance().start(stage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
