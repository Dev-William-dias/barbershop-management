package controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;

public class HomeViewController implements Initializable {

    @FXML
    private AnchorPane HomeAnchorPane;

    @FXML
    private Pane generalDashboard;

    @FXML
    private ImageView wallpaper;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        wallpaperAdjustment();
        
    }    
    
    private void wallpaperAdjustment() {
        
        Image image = new Image("/view/imgs/fundoBarber.png");
        
        wallpaper.setImage(image);
        wallpaper.setPreserveRatio(false);
        wallpaper.setSmooth(true);
        wallpaper.setCache(true);
        
        HomeAnchorPane.widthProperty().addListener((obs, oldValue, newValue) -> {
            wallpaper.fitWidthProperty().set((double) newValue);
        });
        
        HomeAnchorPane.heightProperty().addListener((obs, oldValue, newValue) -> {
            wallpaper.fitHeightProperty().set((double) newValue);
        });
    }
    
}
