package com.example.electricity;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class deleteControll {
    @FXML
    TextField propertyName;
    @FXML
    Label deleted;
    DataBaseConnection connectNow = new DataBaseConnection();
    Connection connectDB = connectNow.getDBConnection();
    public void delete(ActionEvent actionEvent) {
        String name = propertyName.getText();
        deleted.setText("Deleted");
        String sql = "DELETE FROM BramptonHouses WHERE PrpertyOwnerName = ?";
        try(PreparedStatement pstmt = connectDB.prepareStatement(sql)){
            pstmt.setString(1,name);

            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
