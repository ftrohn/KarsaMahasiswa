package com.mycompany.karsamahasiswa;



import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class KarsaMahasiswaApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/com/mycompany/karsamahasiswa/karsa-view.fxml")
        );

        Scene scene = new Scene(loader.load());

        stage.setTitle("KarsaMahasiswa");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}