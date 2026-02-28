package Controller;

import Model.Profile;
import Model.User;
import View.HelloMenu;
import View.ProfileMenu;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

import static View.HelloMenu.stage;

public class LoginController {
    public static LoginController instance = null;
    public TextField usernameFiled;
    public TextField passwordField;

    public LoginController getInstance() {
        if (instance == null) return new LoginController();
        return instance;
    }

    public void Reset(MouseEvent mouseEvent) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setContentText("sure to reset?");
        alert.showAndWait();
        if (alert.getResult().getButtonData() == ButtonBar.ButtonData.OK_DONE) {
            passwordField.setText("");
            usernameFiled.setText("");
        }
    }

    public void Login(MouseEvent mouseEvent) {
        User user = User.getUserByName(usernameFiled.getText());
        if (!checkUsername(user)) return;
        assert user != null;
        if (!checkPassword(user)) return;
        User.setLoggedInUser(user);
        Profile.setCurrentProfile(new Profile(user));
        try {
            usernameFiled.setText("");
            passwordField.setText("");
            ProfileMenu.getInstance().start(stage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private boolean checkPassword(User user) {
        if (!user.getPassword().equals(passwordField.getText())) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("incorrect password");
            alert.show();
            return false;
        }
        return true;
    }

    private static boolean checkUsername(User user) {
        if (user == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("no such user");
            alert.show();
            return false;
        }
        return true;
    }

    public void goToHelloMenu(MouseEvent mouseEvent) {
        try {
            HelloMenu.getInstance().start(stage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
