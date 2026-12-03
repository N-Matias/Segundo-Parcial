/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Clases;
import Enums.TipoDispositivo;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URL;
import java.util.*;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.stage.Modality;

public class VentanaPrincipalController implements Initializable {
    
    private GestorMisiones gestor = new GestorMisiones();
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
          gestor.cargar();
          lvMisiones.getItems().setAll(gestor.getMisiones());
        } catch (IOException e) {
            mostrarAviso("No se pudo cargar la lista de misiones: " + e.getMessage());
        }
    }

    public GestorMisiones getGestor() {
        return gestor;
    }

    public void setGestor(GestorMisiones gestor) {
        this.gestor = gestor;
    }

 

    public ListView<MisionEspacial> getLvMisiones() {
        return lvMisiones;
    }

    public void setLvMisiones(ListView<MisionEspacial> lvMisiones) {
        this.lvMisiones = lvMisiones;
    }
   
    
    private MisionEspacial mision;

    @FXML
    private ListView<MisionEspacial> lvMisiones;
    
    @FXML
    private void agregar(ActionEvent event) {
        abrirFormulario(null);
    }

    @FXML
    private void modificar(ActionEvent event) {
        MisionEspacial seleccionada = lvMisiones.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAviso("Seleccione una mision para modificar.");
            return;
        }
        abrirFormulario(seleccionada);
    }

    @FXML
    private void eliminar(ActionEvent event) {
        MisionEspacial seleccionada = lvMisiones.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAviso("Seleccione una mision para eliminar.");
            return;
        }
        try{
            gestor.eliminar(seleccionada);
            lvMisiones.getItems().setAll(gestor.getMisiones());

        }catch(Exception e){
            mostrarAviso("No se puede eliminar: " + e.getMessage());
        }
        
    }
    @FXML
    private void leerTxt(ActionEvent event) {
         try {
             String contenido = gestor.leerTxt();
             mostrarAviso(contenido);
         } catch (Exception e) {
             mostrarAviso("No se puede leer: " + e.getMessage());
         }
     }

    @FXML
    private void exportarTxtAltoPresupuesto(ActionEvent event) {
         try {
             gestor.exportarTxtAltoPresupuesto();
             mostrarAviso("Archivo alto_presupuesto.txt exportado correctamente.");
         } catch (Exception e) {
             mostrarAviso("No se puede exportar: " + e.getMessage());
         }
     }
    

  


    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error de validación");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
    
    private void abrirFormulario(MisionEspacial misionAEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Formulario.fxml"));
            Parent root = loader.load();

            FormularioController controller = loader.getController();
            controller.setAgencia(gestor.getAgencias());
            controller.setMision(misionAEditar);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle(misionAEditar == null ? "Nueva Mision" : "Modificar Mision");
            stage.setScene(new Scene(root));
            stage.showAndWait();

            if (controller.isConfirmado()) {
                if (misionAEditar == null) {
                    gestor.agregar(controller.getMision());
                } else {
                    int indice = lvMisiones.getSelectionModel().getSelectedIndex();
                    gestor.modificar(indice, controller.getMision());
                }
                lvMisiones.getItems().setAll(gestor.getMisiones());
            }
        } catch (Exception e) {
            mostrarAviso("Error al abrir el formulario: " + e.getMessage());
        }
    }

    private void mostrarAviso(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Aviso");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }}

