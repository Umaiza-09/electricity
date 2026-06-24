package com.example.electricity;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.sql.*;

public class newAddressController {
    @FXML
    TextField NewName;
    @FXML
    TextField Address;
    @FXML
    TextField PC;
    @FXML
    TextField AmtElectricity;
    @FXML
    TextField PricePerUnit;
    @FXML
    Label available;

    DataBaseConnection connectNow = new DataBaseConnection();
    Connection connectDB = connectNow.getDBConnection();
    public void save(ActionEvent actionEvent) {
        String name = NewName.getText();
        String address = Address.getText();
        String pc = PC.getText();
        int amtElectricity = Integer.valueOf(AmtElectricity.getText());
        float price = Float.valueOf(PricePerUnit.getText());
        available.setText("Saved");

        try {
            String sql = "INSERT INTO BramptonHouses (PrpertyOwnerName,Address,PostalCode,AmountElectricityKiloWatt,PricePerKiloWatt) VALUES (?,?,?,?,?)";
            PreparedStatement statement = connectDB.prepareStatement(sql);

            statement.setString(1, name);
            statement.setString(2, address);
            statement.setString(3, pc);
            statement.setInt(4, amtElectricity);
            statement.setFloat(5, price);

            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
