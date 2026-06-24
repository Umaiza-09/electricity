package com.example.electricity;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.util.ResourceBundle;

public class mainController implements Initializable {
    @FXML
    BorderPane mainPane;
    @FXML
    public ComboBox<String> option;
    DataBaseConnection connectNow = new DataBaseConnection();
    Connection connectDB = connectNow.getDBConnection();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Print All");
        option.getItems().addAll("1. Show All Information",
                "2. Calculate the Monthly Bill",
                "3. Show Houses on N Park Dr",
                "4. Show Houses that spent over 1000 kWh",
                "5. Update the Zone",
                "6. Add an Address",
                "7. Delete an Address");
        option.valueProperty().addListener((obs, oldVal, newVal)->{
            if (newVal.equals("1. Show All Information")){
                try {
                    showAllInfo(connectDB);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else if (newVal.equals("2. Calculate the Monthly Bill")) {
                try {
                    monthBill(connectDB);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else if (newVal.equals("3. Show Houses on N Park Dr")) {
                try {
                    showHouses(connectDB);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else if (newVal.equals("4. Show Houses that spent over 1000 kWh")) {
                try {
                    spentOver1000(connectDB);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else if (newVal.equals("5. Update the Zone")) {
                try {
                    update(connectDB);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else if (newVal.equals("6. Add an Address")) {
                try {
                    addAnAddress(connectDB);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else if (newVal.equals("7. Delete an Address")) {
                try {
                    delAnAddress(connectDB);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });

    }

    private void delAnAddress(Connection connectDB) throws IOException {
        VBox view = FXMLLoader.load(getClass().getResource("Delete.fxml"));
        mainPane.setCenter(view);

    }

    private void addAnAddress(Connection connectDB) throws IOException {
        VBox view = FXMLLoader.load(getClass().getResource("Address.fxml"));
        mainPane.setCenter(view);
    }

    private void update(Connection connectDB) throws IOException {
        VBox view = FXMLLoader.load(getClass().getResource("Update.fxml"));
        mainPane.setCenter(view);
    }
    private void spentOver1000(Connection connectDB) throws IOException {
        VBox view = FXMLLoader.load(getClass().getResource("spentOver1000.fxml"));
        mainPane.setCenter(view);
    }

    private void showHouses(Connection connectDB) throws IOException {
        VBox view = FXMLLoader.load(getClass().getResource("houseNPark.fxml"));
        mainPane.setCenter(view);
    }

    private void monthBill(Connection connectDB) throws IOException {
        VBox view = FXMLLoader.load(getClass().getResource("monthlyBill.fxml"));
        mainPane.setCenter(view);
    }

    private void showAllInfo(Connection connectDB) throws IOException {
        VBox view = FXMLLoader.load(getClass().getResource("electricityInfo.fxml"));
        mainPane.setCenter(view);
    }

}
