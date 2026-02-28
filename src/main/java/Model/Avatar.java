package Model;

import javafx.scene.image.Image;

import java.net.URL;
import java.util.ArrayList;
import java.util.Objects;

public class Avatar {
    public static ArrayList<Image> allImages = new ArrayList<>();
    public static int numberOfAvatars = 6;
    Profile profile;
    URL url;
    Image image;
    public static final String source = "C:\\Users\\mohamadreza\\java\\proj\\graphic1\\src\\main\\resources\\PNG\\avatar";

    public Avatar(Profile profile, URL url, Image image) {
        this.profile = profile;
        this.url = url;
        this.image = image;
    }

    public static String getAvatarAddressByNumber(int n) {
        return source + n + ".png";
    }

    public Profile getProfile() {
        return profile;
    }

    public URL getUrl() {
        return url;
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public static int getNumberOfAvatars() {
        return numberOfAvatars;
    }

    public Image getImage() {
        return image;
    }
}
