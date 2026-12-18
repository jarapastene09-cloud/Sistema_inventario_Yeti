package com.mycompany.sistemaarriendoequiposyeti;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(App.class.getResource("/com/mycompany/sistemaarriendoequiposyeti/view/Equipos-view.fxml"));
        Scene scene = new Scene(root);
        scene.getStylesheets().add(App.class.getResource("/com/mycompany/sistemaarriendoequiposyeti/view/yeti.css").toExternalForm());
        stage.setTitle("Yeti | Inventario de arriendo");
        stage.setScene(scene);
        Rectangle2D area = Screen.getPrimary().getVisualBounds();
        stage.setWidth(Math.min(1000, area.getWidth()));
        stage.setHeight(Math.min(690, area.getHeight()));
        stage.setX(area.getMinX() + (area.getWidth() - stage.getWidth()) / 2);
        stage.setY(area.getMinY() + (area.getHeight() - stage.getHeight()) / 2);
        stage.setMinWidth(Math.min(900, area.getWidth()));
        stage.setMinHeight(Math.min(580, area.getHeight()));
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
