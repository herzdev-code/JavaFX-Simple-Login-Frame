package com.example.javafxprojects;
import javafx.application.*;
import javafx.geometry.Pos;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.stage.*;
import javafx.scene.layout.*;
public class FXSadeLogin extends Application{
    public void start(Stage pStage){
        Label lblAd = new Label("İstifadəçi adı:");
        Label lblParol = new Label("Şifrə:");

        TextField txtAd = new TextField();
        PasswordField pParol = new PasswordField();

        Button btnDaxil = new Button("Daxil ol");
        Button btnLegv = new Button("Ləğv et");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setVgap(10);
        grid.setHgap(10);

        HBox duymeler = new HBox(10,btnDaxil,btnLegv);
        duymeler.setAlignment(Pos.CENTER);

        grid.add(lblAd,0,0);
        grid.add(txtAd,0,1);
        grid.add(lblParol,1,0);
        grid.add(pParol,1,1);
        grid.add(duymeler,0,2,2,1);

        pStage.setTitle("Daxil ol");
        Scene s = new Scene(grid,400,200);
        pStage.setScene(s);
        pStage.show();
    }
    public static void main(String[] args){
        launch(args);
    }
}
