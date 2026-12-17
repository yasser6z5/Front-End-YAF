/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package applicationfront.end.yaf.view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.MenuItem;

/**
 *
 * @author Godsfavor
 */
public class FXMLMenuController {
    @FXML
    MenuItem menuItemReport;
    
    public void handleImprimirAction(ActionEvent event){
        new Alert(Alert.AlertType.WARNING,
                "Se ha pulsado Imprimir !!\n Aun no implementado",
                ButtonType.OK).show();
    }
}
