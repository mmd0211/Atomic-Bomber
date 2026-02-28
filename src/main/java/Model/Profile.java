package Model;

import Controller.AvatarController;

import java.util.ArrayList;

public class Profile {
    Avatar avatar;
    static Profile currentProfile = null;
    private static ArrayList<Profile> allProfiles = new ArrayList<>();
    User user;

    public Profile(User user) {
        AvatarController.getInstance().setRandomAvatar(this);
        this.user = user;
        allProfiles.add(this);
    }

    public void setUser(User user) {
        this.user = user;
    }


    public User getUser() {
        return user;
    }

    public void setAvatar(Avatar avatar) {
        this.avatar = avatar;
    }

    public Avatar getAvatar() {
        return avatar;
    }

    public static Profile getCurrentProfile() {
        return currentProfile;
    }

    public static void setCurrentProfile(Profile currentProfile) {
        Profile.currentProfile = currentProfile;
    }
}
