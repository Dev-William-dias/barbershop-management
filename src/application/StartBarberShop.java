package application;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class StartBarberShop extends Application {

    private static Scene mainScene;

    @Override
    public void start(Stage primaryStage) throws Exception {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/HomeView.fxml"));
            AnchorPane anchorPane = loader.load();
    
            mainScene = new Scene(anchorPane);
            primaryStage.setScene(mainScene);
            primaryStage.getIcons().add(new Image(getClass().getResourceAsStream("/view/imgs/icons/barber_shop2.png")));
            primaryStage.setResizable(true);
            primaryStage.setTitle("Home");
            primaryStage.show();
        } catch (IOException e) {
            System.out.println("Erro: "+ e.getMessage());
        }
    }
    
    
    public static Scene getMainScene() {
        return mainScene;
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
