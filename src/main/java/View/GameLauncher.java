package View;

import Animations.EnemyExplosion;
import Animations.EnemyMovingAnimation;
import Animations.FlightMovingAnimation;
import Controller.BombController;
import Controller.FlightController;
import Controller.GameController;
import Model.*;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.util.Random;

import static Controller.GameController.endGame;

public class GameLauncher extends Application {
    public static GameLauncher instance;
    public boolean isLastTankReleased = false;
    public boolean isLastMigReleased = false;
    @FXML
    private Button resumeButton;

    public static GameLauncher getInstance() {
        if (instance == null) instance = new GameLauncher();
        return instance;
    }

    public static boolean isGameStarted = false;

    MenuButton menuButton;

    public Button pauseButton = null;
    public VBox dataBox = null;

    @FXML
    private VBox pauseVbox = null;
    private Label remainingCluster = null;
    private Label remainingRadioActive = null;


    @FXML
    Label kills = new Label();
    Label waveNumber = null;
    @FXML
    Label remainingRespawns = null;
    Label canUseIceMode = null;
    public static final Random random = new Random();
    public Timeline timeline = null;
    public FlightMovingAnimation flightTransition;


    public Stage stage = null;
    public Flight flight = null;
    public Game game;

    public AnchorPane anchorPane = null;
    //    public static AnchorPane staticAnchorPane = null;
    public Media media;
    public MediaPlayer mediaPlayer = null;
    public static int wave = 1;
    private Timeline animation;
    public static boolean isPaused = false;


    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/FXML/Game.fxml"));
        Scene scene = new Scene(root, Game.WIDTH, Game.HEIGHT);
        stage.setScene(scene);
        stage.setTitle("Atomic Bomber");
        stage.centerOnScreen();
        stage.show();
        this.stage = stage;
        addIcon(stage);


    }

    public void initialize() {
//        setStopRunningProgramWhenPaused();
//        staticAnchorPane = anchorPane;
        System.out.println(this.anchorPane + " in initialize");
        createAndSetGameBackground();
        createAndImportFlight();
        initializingOtherControllers();
        setFlightController();
        launchWave(1);
        Tank.speed = SettingMenu.tankSpeed;
        Mig.speed = SettingMenu.migSpeed;
    }

    private void setStopRunningProgramWhenPaused() {

        animation = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            if (!isPaused) {
                // Your animation logic here
                System.out.println("Animating...");
            }
        }));
        animation.setCycleCount(Timeline.INDEFINITE);
        animation.play();

//        pauseButton.setOnAction(e -> isPaused = true);
//        resumeButton.setOnAction(e -> isPaused = false);
    }

    private void initializingOtherControllers() {
        GameController.gameLauncher = this;
        EnemyExplosion.gameLauncher = this;
        BombController.gamelauncher = this;
        FlightController.setAnchorPane(this.anchorPane);
        FlightController.gamelauncher = this;
        FlightMovingAnimation.flightController = FlightController.getInstance();
        FlightController.flight = this.flight;
    }


    public void launchWave(int wave) {
        if (wave == 1) {
            if (flightTransition != null) flightTransition.stop();
        }
        System.out.println("current wave:" + wave);
        if (wave > 1) {
            clearDataBox();

        }
        game = new Game(this);
        game.flight = this.flight;
        resetFlight();
        Platform.runLater(() -> flight.requestFocus());
        addGroupObjectsOfGameToPane();
        setFlightTransition();

        createBulding();
        createStrongHold();
        createTrees();

        createDataBox();
        playRandomMusic();
        alignScoreBox();
        importRandomTrucks();
        if (wave == 2) {
            importRandomTanks();

        }
        if (wave == 3) {
            importRandomMigs();
        }

    }

    private void resetFlight() {
        Flight.getInstance().setX(Flight.x);
        Flight.getInstance().setY(Flight.y);
        Flight.getInstance().setAngle(0);
        Flight.getInstance().setRotate(0);

    }

    private void importRandomTanks() {
        timeline = new Timeline();
        double duration = SettingMenu.tankComingDuration / game.getLevelInInt();
        KeyFrame keyFrame1 = new KeyFrame(Duration.seconds(duration), e -> createTanks());
        KeyFrame keyFrame2 = new KeyFrame(Duration.seconds(duration * 2), e -> createTanks());
        KeyFrame keyFrame3 = new KeyFrame(Duration.seconds(duration * 3), e -> {
            createTanks();
            game.isLastTankReleased = true;
        });

        timeline.getKeyFrames().addAll(keyFrame1, keyFrame2, keyFrame3);
        timeline.play();
    }

    private void importRandomMigs() {
        timeline = new Timeline();
        double duration = (double) SettingMenu.migComingDuration / (double) game.getLevelInInt();
        KeyFrame keyFrame1 = new KeyFrame(Duration.seconds(duration), e -> createMig());
        KeyFrame keyFrame2 = new KeyFrame(Duration.seconds(duration * 2), e -> createMig());
        KeyFrame keyFrame3 = new KeyFrame(Duration.seconds(duration * 3), e -> {
            createMig();
            game.isLastMigReleased = true;
        });

        timeline.getKeyFrames().addAll(keyFrame1, keyFrame2, keyFrame3);
        timeline.play();
    }

    public Tank createTanks() {
        Tank newTank = new Tank(random.nextDouble(1, 50), Tank.heightFromGround, 50, 25, game);
        newTank.enemyMovingAnimation = new EnemyMovingAnimation(anchorPane, newTank, Tank.speed);
        newTank.enemyMovingAnimation.play();
        return newTank;
    }

    private void clearDataBox() {
        remainingRespawns.setText("");
        remainingCluster.setText("");
        remainingRadioActive.setText("");
        canUseIceMode.setText("");
        waveNumber.setText("");
        kills.setText("");
    }


    private void alignScoreBox() {
        AnchorPane.setRightAnchor(pauseVbox, Game.WIDTH / 2);
        AnchorPane.setBottomAnchor(pauseVbox, Game.HEIGHT / 2);
        AnchorPane.setRightAnchor(anchorPane, 20.0);
    }

    private void addIcon(Stage stage) {
        stage.getIcons().add(new Image(getClass().getResource("/PNG/assets/screenshot.png").toExternalForm()));
    }

    private void createDataBox() {
        this.dataBox = new VBox();
        anchorPane.getChildren().add(dataBox);
        AnchorPane.setTopAnchor(dataBox, 40.0);
        AnchorPane.setRightAnchor(dataBox, 40.0);
        kills = new Label("kills: " + game.allKills);
        dataBox.getChildren().add(kills);

        remainingRespawns = new Label(" respawn remains: " + flight.remainingRespawns);
        dataBox.getChildren().add(remainingRespawns);

        canUseIceMode = new Label(" Ice Mode : " + game.canUseIceMode + "/5");
        dataBox.getChildren().add(canUseIceMode);

        remainingCluster = new Label(" cluster: " + game.remainingCluster);
        dataBox.getChildren().add(remainingCluster);
        remainingRadioActive = new Label(" radio active: " + game.remainingRadioActive);
        dataBox.getChildren().add(remainingRadioActive);

        waveNumber = new Label(" wave: " + wave);
        dataBox.getChildren().add(waveNumber);
    }

    public void updateLabelText() {
        remainingRespawns.setText(" respawn remains: " + flight.remainingRespawns);
    }

    public void updateCanUseIceMode() {
        canUseIceMode.setText("Ice Mode : " + game.canUseIceMode + "/5");
    }

    public void updateKills() {
        kills.setText(" kills: " + game.allKills);
    }

    public void updateCluster() {
        remainingCluster.setText(" cluster: " + game.remainingCluster);
    }

    public void updateRadioActive() {
        remainingRadioActive.setText(" radio active: " + game.remainingRadioActive);
    }


    private void createStrongHold() {
        new StrongHold(850, Game.HEIGHT - 120, 40, 70, game, "strongHold");
        new StrongHold(1070, Game.HEIGHT - 90, 40, 70, game, "strongHold");

    }

    private void createBulding() {
        new Bulding(650, Game.HEIGHT - 120, 40, 70, game, "building");
        new Bulding(970, Game.HEIGHT - 90, 40, 70, game, "building");
    }


    private Mig createMig() {
        Mig newMig = new Mig(random.nextDouble(1, 100), Mig.y, 40, 20, game);
        newMig.enemyMovingAnimation = new EnemyMovingAnimation(anchorPane, newMig, Mig.speed);
        newMig.enemyMovingAnimation.play();
        return newMig;
    }


    private void createTrees() {
        new Tree(450, Game.HEIGHT - 100, 40, 70, game, 1);
        new Tree(770, Game.HEIGHT - 90, 40, 70, game, 2);
        new Tree(100, Game.HEIGHT - 80, 40, 70, game, 3);
    }

    public void importRandomTrucks() {
        timeline = new Timeline();
        KeyFrame keyFrame1 = new KeyFrame(Duration.seconds(0), e -> createTruck());
        KeyFrame keyFrame2 = new KeyFrame(Duration.seconds(5), e -> createTruck());
        KeyFrame keyFrame3 = new KeyFrame(Duration.seconds(10), e -> createTruck());
        timeline.getKeyFrames().addAll(keyFrame1, keyFrame2, keyFrame3);
        timeline.play();
    }

    private Truck createTruck() {
        Truck newTruck = new Truck(random.nextDouble(1, 100), Truck.heightFromGround, 40, 20, game);
        newTruck.enemyMovingAnimation = new EnemyMovingAnimation(anchorPane, newTruck, Truck.speed);
        newTruck.enemyMovingAnimation.play();
        return newTruck;
    }


    private void addGroupObjectsOfGameToPane() {
        anchorPane.getChildren().add(game.bombs);
        anchorPane.getChildren().add(game.enemies);
        anchorPane.getChildren().add(game.rockets);
    }

    private void setFlightTransition() {
        if (flightTransition != null) flightTransition.stop();
        flightTransition = FlightMovingAnimation.getInstance();
        flightTransition.play();
        flight.flightMovingAnimation = flightTransition;
    }

    private void setFlightController() {
        FlightController.flight = flight;
        FlightController.getInstance().setTheFlightKeyControllers();
    }

    private void createAndSetGameBackground() {
        Image backImage = new Image(Game.class.getResource("/PNG/gameBackground.png").toExternalForm(), Game.WIDTH, Game.HEIGHT, false, false);
        BackgroundImage backgroundImage = new BackgroundImage(backImage, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
        anchorPane.setBackground(new Background(backgroundImage));
        System.out.println(anchorPane + " in set back");


    }


    public void createAndImportFlight() {
        flight = Flight.getInstance();
        anchorPane.getChildren().add(flight);

    }


    public void updateLabelText(KeyEvent keyEvent) {
        if (keyEvent.getCode().equals(KeyCode.DIGIT2)) {
            remainingRespawns.setText(String.valueOf(Integer.parseInt(remainingRespawns.getText()) + 1));
            updateLabelText();
        }
    }


    public void pause(MouseEvent mouseEvent) {
        GameLauncher.isPaused = !GameLauncher.isPaused;
        pauseVbox.setVisible(!pauseVbox.isVisible());
        if (this.menuButton != null) menuButton.setVisible(false);
    }


    public void resume(MouseEvent mouseEvent) {
        pause(mouseEvent); // resuming game
    }

    public void stopTheMusic() {
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
    }

    public void stopMusic(MouseEvent mouseEvent) {
        if (mediaPlayer != null) {
            if (mediaPlayer.isMute()) {
                mediaPlayer.play();
                return;
            }
            mediaPlayer.pause();
        }
    }

    public void quitWithoutSave(MouseEvent mouseEvent) {
        endGame();

    }

    public void saveAndQuit(MouseEvent mouseEvent) {
        endGame();

    }

    public void showKeyHelps(MouseEvent mouseEvent) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        String controllerInformation = "rotate UP : " + flight.rotateUp.getName();
        controllerInformation += "\n rotate right: " + flight.rotateRight.getName();
        controllerInformation += " \nrotate left: " + flight.rotateLeft.getName();
        controllerInformation += " \nrotate down: " + flight.rotateDown.getName();
        controllerInformation += " \nshoot bomb: " + flight.shootBomb.getName();
        controllerInformation += " \nrotate cluster: " + flight.shootClusterBomb.getName();
        controllerInformation += " \nrotate radioActive: " + flight.shootRadioActiveBomb.getName();
        alert.setContentText(controllerInformation);
        alert.showAndWait();

    }

    public void changeMusic(MouseEvent mouseEvent) {
        menuButton = new MenuButton("music setting");
        menuButton.getItems().add(new MenuItem("music1"));
        menuButton.getItems().add(new MenuItem("music2"));
        menuButton.getItems().add(new MenuItem("music3"));
        menuButton.getItems().add(new MenuItem("mute music"));
        anchorPane.getChildren().add(menuButton);
        menuButton.setLayoutX(700);
        menuButton.setLayoutY(300);
        menuButton.show();
        for (MenuItem item : menuButton.getItems()) {
            item.setOnAction(event -> {
                mediaPlayer.stop();
                if (item.getText().equals("mute music")) return;
                String musicFile = "C:/Users/mohamadreza/java/proj/graphic1/src/main/resources/Sound/" + item.getText() + ".mp3"; // Replace with the path to your audio file
                Media sound = new Media(new File(musicFile).toURI().toString());
                mediaPlayer = new MediaPlayer(sound);
                mediaPlayer.play();
            });
        }

    }

    public void playRandomMusic() {
        String musicFile = "C:/Users/mohamadreza/java/proj/graphic1/src/main/resources/Sound/music1.mp3"; // Replace with the path to your audio file
        Media sound = new Media(new File(musicFile).toURI().toString());
        mediaPlayer = new MediaPlayer(sound);
        mediaPlayer.play();
    }




}
