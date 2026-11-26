/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Clases;
import Enums.TipoDispositivo;
import java.net.URL;
import java.util.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.control.*;
/**
 * FXML Controller class
 *
 * @author Matias
 */
public class FormularioController implements Initializable {

    @FXML
    private TextField txtId;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtDestino;

    @FXML
    private TextField txtPresupuesto;
    
    @FXML
    private TextField txtDuracion;

    @FXML
    private ComboBox<String> tipoMision;
   
    @FXML
    private ComboBox<TipoDispositivo> tipoDispositivo;

    @FXML
    private ComboBox<AgenciaEspacial> cmbAgencia;

    public ComboBox<AgenciaEspacial> getAgencia() {
        return cmbAgencia;
    }

    public void setAgencia(List<AgenciaEspacial> agencias) {
        cmbAgencia.getItems().setAll(agencias);
    }
    
    
    public MisionEspacial getMision() {
        return mision;
    }

    public void setMision(MisionEspacial mision) {
        this.mision = mision;
    }

    public boolean isConfirmado() {
        return confirmado;
    }

    public void setConfirmado(boolean confirmado) {
        this.confirmado = confirmado;
    }
    
    
    
    private MisionEspacial mision;
    private boolean confirmado = false;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }
    
    
    
}
