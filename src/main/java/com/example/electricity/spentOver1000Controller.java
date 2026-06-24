package com.example.electricity;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;

import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ResourceBundle;

public class spentOver1000Controller implements Initializable {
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
        personName.getItems().clear();
        address.getItems().clear();
        pc.getItems().clear();
        amtElectricity.getItems().clear();
        monthlyBill.getItems().clear();
        pricePerUnit.getItems().clear();
        zone.getItems().clear();
        String connectQuery = "select PrpertyOwnerName,Address,AmountElectricityKiloWatt from BramptonHouses where AmountElectricityKiloWatt>1000";
        try(Statement statement = connectDB.createStatement();
            ResultSet queryOutput = statement.executeQuery(connectQuery)){
            while (queryOutput.next()){
                String name = queryOutput.getString("PrpertyOwnerName");
                String Address = queryOutput.getString("Address");
                String amtelectricity = queryOutput.getString("AmountElectricityKiloWatt");
                personName.getItems().add(name);
                address.getItems().add(Address);
                amtElectricity.getItems().add(amtelectricity);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
