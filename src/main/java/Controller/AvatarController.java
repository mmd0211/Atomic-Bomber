package Controller;

import Model.Avatar;
import Model.Profile;
import View.AvatarMenu;
import View.ProfileMenu;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;

import java.net.URL;
import java.util.Random;

import static Model.Avatar.getAvatarAddressByNumber;
import static View.HelloMenu.stage;

public class AvatarController {
    public static AvatarController instance = null;

    public static AvatarController getInstance() {
        if (instance == null) return new AvatarController();
        return instance;
    }

    public static void goToProfileMenu() {
        try {
            ProfileMenu.getInstance().start(stage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void setRandomAvatar(Profile profile) {
        Random random = new Random();
        int a = random.nextInt(1, Avatar.numberOfAvatars);
        String address = Avatar.source + a + ".png";
        URL avatarURL = getClass().getResource(address);
        profile.setAvatar(new Avatar(profile, getClass().getResource(address), new Image(address)));
    }


    public static void setNewAvatar(int n) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setContentText("Sure to change Avatar??");
        alert.showAndWait();
        if (alert.getResult().equals(ButtonType.OK)) {
            Profile.getCurrentProfile().setAvatar(new Avatar(Profile.getCurrentProfile(), AvatarMenu.class.getResource(getAvatarAddressByNumber(n)), new Image(getAvatarAddressByNumber(n))));
            Alert alert1 = new Alert(Alert.AlertType.INFORMATION);
            alert1.setContentText("avatar changed");
            alert1.show();
            alert1.setOnCloseRequest(dialogEvent -> {
                goToProfileMenu();
            });
        }
    }

    public static void setNewAvatar(String address) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setContentText("Sure to change Avatar??");
        alert.showAndWait();
        if (alert.getResult().equals(ButtonType.OK)) {
            Profile.getCurrentProfile().setAvatar(new Avatar(Profile.getCurrentProfile(), AvatarMenu.class.getResource(address), new Image(address)));
        }
    }
}
