/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package applicationfront.end.yaf.view;

import applicationfront.end.yaf.client.PlayerClient;
import applicationfront.end.yaf.model.Players;
import jakarta.ws.rs.core.GenericType;
import java.util.List;
import java.util.logging.Logger;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 *
 * @author Godsfavor
 */
public class PlayerViewController {
    private static final Logger LOGGER=Logger.getLogger("applicationfront.end.yaf.view");
    
    @FXML 
   private TableView tvPlayers;
  
   @FXML 
   private TableColumn colId;
   
   @FXML 
   private TableColumn colFirstName;
         
   @FXML 
   private TableColumn colLastName; 
           
   @FXML 
   private TableColumn colJersey;
   
    @FXML 
   private MenuItem miDelete ;
 
   @FXML 
   private TableColumn colPosition;
   
   @FXML 
   private TableColumn colBirthDate;
   
   @FXML 
   private TableColumn colTeam;       

   private PlayerClient client;
   @FXML
   public void initialize(){
    try{   
       //set cell value factories for each column
        this.colId.setCellValueFactory(new PropertyValueFactory<>("playerId"));
        this.colFirstName.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        this.colLastName.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        this.colJersey.setCellValueFactory(new PropertyValueFactory<>("jerseyNumber"));
        this.colPosition.setCellValueFactory(new PropertyValueFactory<>("position"));
        this.colBirthDate.setCellValueFactory(new PropertyValueFactory<>("birthDate"));
        //this.colTeam.setCellValueFactory(new PropertyValueFactory<>("teamId"));
        //get data for all players
        client=new PlayerClient();
        List<Players> players=client.findAll_XML(new GenericType<List<Players>>() {});
        //set 
        ObservableList<Players> playersData=FXCollections.observableArrayList(players);
        this.tvPlayers.setItems(playersData);
        //set multiselection
        this.tvPlayers.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        //add delete menuitem ActionEvent handler 
        this.miDelete.setOnAction(this::handleOnDelete);
    }catch (Exception e) {
        LOGGER.warning(e.getLocalizedMessage());
        Alert alert=new Alert(Alert.AlertType.ERROR,
                        e.getLocalizedMessage(),
                        ButtonType.OK);
        alert.showAndWait();
        
           
       }
    }

   /**
    * delete action event handler deletes all selected rows
    * @param e the ActionEvent object
    */
   
   
    private void handleOnDelete(ActionEvent event) {
        try{ 
            //get selected rows
            List<Players> selectedPlayers=
                this.tvPlayers.getSelectionModel().getSelectedItems();
            //for each selected user we delete it
            for (Players p : selectedPlayers)
                //remove user in the server side
                this.client.remove(p.getPlayerId().toString());
           //remove selected player in the server side
            this.tvPlayers.getItems().removeAll(selectedPlayers);
            //refresh table
            this.tvPlayers.refresh();
            
        }catch (Exception e){
            LOGGER.warning(e.getLocalizedMessage());
            Alert alert=new Alert(Alert.AlertType.ERROR,
                            e.getLocalizedMessage(),
                            ButtonType.OK);
            alert.showAndWait();
        }
    }
}
