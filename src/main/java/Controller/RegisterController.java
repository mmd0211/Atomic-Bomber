package Controller;

import Model.User;
import View.HelloMenu;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

import static View.HelloMenu.stage;

public class RegisterController {
    public static RegisterController instance = null;

    public RegisterController getInstance() {
        if (instance == null) return new RegisterController();
        return instance;
    }

    public TextField usernameFiled;
    public TextField passwordField;


    public boolean checkUsernameRegistration() {
        if (usernameFiled.getText().length() < 1) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("too short username");
            alert.setHeaderText("invalid user name");
            alert.show();
            return false;
        }
        return true;
    }


    private boolean checkPasswordRegistration() {
        if (passwordField.getText().length() < 1) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("too short password");
            alert.setHeaderText("invalid pass");
            alert.show();
            return false;
        }
        return true;
    }

    public void SignUp(MouseEvent mouseEvent) {
        if (checkUsernameRegistration() && checkPasswordRegistration() && checkIsUniqueUsername()) {
            User newUser = new User(passwordField.getText(), usernameFiled.getText());
            UserController.getInstance().registerUser(newUser);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Registered Successfully!");
            alert.show();
            try {
                HelloMenu.getInstance().start(stage);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        passwordField.setText("");
        usernameFiled.setText("");
    }

    private boolean checkIsUniqueUsername() {
        for (User user : User.getAllUsers()) {
            if (user.getUsername().equals(usernameFiled.getText())) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Username is taken!");
                alert.show();
                return false;
            }
        }
        return true;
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

    public void goToHelloMenu(MouseEvent mouseEvent) {
        try {
            HelloMenu.getInstance().start(stage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
