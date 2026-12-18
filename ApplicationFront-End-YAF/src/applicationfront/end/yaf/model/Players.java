/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package applicationfront.end.yaf.model;

import jakarta.json.bind.annotation.JsonbTransient;


import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;

/**
 *
 * @author Godsfavor
 */


@XmlRootElement
public class Players implements Serializable {

    private static final long serialVersionUID = 1L;
    
    private SimpleIntegerProperty playerId;
    
    private SimpleStringProperty firstName;
   
    private SimpleStringProperty lastName;
 
    private SimpleIntegerProperty jerseyNumber;
  
    private SimpleStringProperty position;
   
    private SimpleObjectProperty<Date> birthDate;
   
   
    /**private Teams teamId;
    private List<MatchPlayers> matchPlayersList;*/
 
    public Players(){
        super();
        this.firstName = new SimpleStringProperty();
        this.lastName = new SimpleStringProperty();
        this.position =  new SimpleStringProperty();
        this.jerseyNumber = new SimpleIntegerProperty();
        this.playerId = new SimpleIntegerProperty();
        this.birthDate = new SimpleObjectProperty();
        
    }

    public Players(Integer playerId, String firstName, String lastName,Integer jerseyNumber, String position, Date birthDate) {
        super();
        this.playerId =new SimpleIntegerProperty(playerId);
        this.firstName = new SimpleStringProperty(firstName);
        this.lastName = new SimpleStringProperty(lastName);
        this.jerseyNumber = new SimpleIntegerProperty(jerseyNumber);
        this.position =new SimpleStringProperty(position);
        this.birthDate = new SimpleObjectProperty(birthDate);
    }
    
   
   
    
    
    public Integer getPlayerId() {
        return playerId.get();
    }

    public void setPlayerId(Integer playerId) {
        this.playerId.set(playerId);
    }

    public String getFirstName() {
        return firstName.get();
    }

    public void setFirstName(String firstName) {
        this.firstName.set(firstName);
    }

    public String getLastName() {
        return lastName.get();
    }

    public void setLastName(String lastName) {
        this.lastName.set(lastName);
        
    }

    public int getJerseyNumber() {
        return jerseyNumber.get();
    }

    public void setJerseyNumber(int jerseyNumber) {
        this.jerseyNumber .set(jerseyNumber); 
    }

    public String getPosition() {
        return position.get();
    }

    public void setPosition(String position) {
        this.position .set(position);
    }

    public Date getBirthDate() {
        return birthDate.get();
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate.set(birthDate);
    }

   /** public Teams getTeamId() {
        return teamId;
    }

    public void setTeamId(Teams teamId) {
        this.teamId = teamId;
    }**/

    

    

   

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (this.playerId != null ? playerId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Players)) {
            return false;
        }
        Players other = (Players) object;
        if ((this.playerId == null && other.playerId != null) || (this.playerId != null && !this.playerId.equals(other.playerId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.Players[ playerId=" + playerId + " ]";
    }
    
}
