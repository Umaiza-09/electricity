package com.example.electricity;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ResourceBundle;

public class UpdateController implements Initializable {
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
        String sql1 = "UPDATE BramptonHouses SET Zone = 'Green' where AmountElectricityKiloWatt < 800";
        String sql2 = "UPDATE BramptonHouses SET Zone = 'Yellow' where AmountElectricityKiloWatt BETWEEN 800 and 1500";
        String sql3 = "UPDATE BramptonHouses SET Zone = 'Red' where AmountElectricityKiloWatt > 1500";
        String connectQuery = "select * from BramptonHouses";
        try(Statement statement = connectDB.createStatement();
            ResultSet queryOutput = statement.executeQuery(connectQuery)){
            while (queryOutput.next()) {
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
                zone.getItems().add(Zone);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        try (PreparedStatement preparedStatement = connectDB.prepareStatement(sql1)) {
            preparedStatement.executeUpdate();
        }
        catch (Exception e){
            e.printStackTrace();
        }
        try (PreparedStatement preparedStatement = connectDB.prepareStatement(sql2)) {
            preparedStatement.executeUpdate();
        }
        catch (Exception e){
            e.printStackTrace();
        }
        try (PreparedStatement preparedStatement = connectDB.prepareStatement(sql3)) {
            preparedStatement.executeUpdate();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
