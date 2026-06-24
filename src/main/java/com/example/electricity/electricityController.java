package com.example.electricity;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ResourceBundle;

public class electricityController implements Initializable {
    @FXML
    private ListView<String> personName;
    @FXML
    private ListView<String> address;
    @FXML
    private ListView<String> pc;
    @FXML
    private ListView<String> amtElectricity;
    @FXML
    private ListView<String> monthlyBill;
    @FXML
    private ListView<String> pricePerUnit;
    @FXML
    private ListView<String> zone;
    DataBaseConnection connectNow = new DataBaseConnection();
    Connection connectDB = connectNow.getDBConnection();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        System.out.println("Print All");
        personName.getItems().clear();
        address.getItems().clear();
        pc.getItems().clear();
        amtElectricity.getItems().clear();
        monthlyBill.getItems().clear();
        pricePerUnit.getItems().clear();
        zone.getItems().clear();
        String connectQuery = "select * from BramptonHouses";
        try(Statement statement = connectDB.createStatement();
            ResultSet queryOutput = statement.executeQuery(connectQuery)){
            while (queryOutput.next()){
                String name = queryOutput.getString("PrpertyOwnerName");
                String Address = queryOutput.getString("Address");
                String PostalCode = queryOutput.getString("PostalCode");
                String amtelectricity = queryOutput.getString("AmountElectricityKiloWatt");
                String monthBill = queryOutput.getString("MonthBill");
                String priceUnit = queryOutput.getString("PricePerKiloWatt");
                String Zone = queryOutput.getString("Zone");
                personName.getItems().add(name);
                address.getItems().add(Address);
                pc.getItems().add(PostalCode);
                amtElectricity.getItems().add(amtelectricity);
                pricePerUnit.getItems().add(priceUnit);

            }
        }catch (Exception e){
            e.printStackTrace();
        }
}}
