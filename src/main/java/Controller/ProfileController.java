package Controller;

import Model.Profile;
import Model.User;
import View.AvatarMenu;
import View.HelloMenu;
import View.MainMenu;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

import static View.HelloMenu.stage;

public class ProfileController {
    public static ProfileController instance = null;
    public BorderPane rootPane;
    public VBox vbox;
    public TextField newUsernameTextField;
    public TextField newPasswordTextField;
    public Button newUserPassSelected;

    public static ProfileController getInstance() {
        if (instance == null) return new ProfileController();
        return instance;
    }

    public void showData(MouseEvent mouseEvent) {
        Profile profile = Profile.getCurrentProfile();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText("Your Data");
        alert.setContentText("name: " + profile.getUser().getUsername() + "\n pass: " + profile.getUser().getPassword());
        alert.show();
    }

    public void goToHelloMenu(MouseEvent mouseEvent) {
        Profile.setCurrentProfile(null);
        User.setLoggedInUser(null);
        try {
            HelloMenu.getInstance().start(stage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void changeUserPass(MouseEvent mouseEvent) {
        newPasswordTextField.setVisible(true);
        newUsernameTextField.setVisible(true);
        newUserPassSelected.setVisible(true);
    }


    public void applyForChangingData(MouseEvent mouseEvent) {
        if (!(User.getUserByName(newUsernameTextField.getText()) == null)) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Username is taken!");
            alert.show();
            return;
        }
        User currentUser = Profile.getCurrentProfile().getUser();
        currentUser.setUsername(newUsernameTextField.getText());
        currentUser.setPassword(newPasswordTextField.getText());
        newUsernameTextField.setText("");
        newPasswordTextField.setText("");
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("User Pass changed successfully!");
        alert.show();
        newPasswordTextField.setVisible(false);
        newUsernameTextField.setVisible(false);
        newUserPassSelected.setVisible(false);
    }

    public void deleteAccount(MouseEvent mouseEvent) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setContentText("Sure to delete account??????");
        alert.showAndWait();
        if (alert.getResult().equals(ButtonType.CANCEL))
            return;
        Profile.getCurrentProfile().getUser().deleteUser();
        Alert alert1 = new Alert(Alert.AlertType.INFORMATION);
        alert1.setContentText("account deleted successfully!");
        alert1.show();
        try {
            HelloMenu.getInstance().start(stage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void goToAvatarMenu(MouseEvent mouseEvent) {
        try {
            AvatarMenu.getInstance().start(stage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public void goToMainMenu(MouseEvent mouseEvent) {
        try {
            MainMenu.getInstance().start(stage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
