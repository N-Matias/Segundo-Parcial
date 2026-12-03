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
    private Button guardar;
    
    @FXML
    private Button cancelar;
    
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
    private TextField txtAstronautas;
    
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
    if (mision != null) {
        txtId.setText(String.valueOf(mision.getIdMision()));
        txtId.setDisable(true);
        txtNombre.setText(mision.getNombre());
        txtDestino.setText(mision.getDestino());
        txtPresupuesto.setText(String.valueOf(mision.getPresupuesto()));
        txtDuracion.setText(String.valueOf(mision.getDuracionEstimadaDias()));
        cmbAgencia.setValue(mision.getAgencia());

        if (mision instanceof MisionTripulada tripulada) {
            tipoMision.setValue("Tripulada");
            txtAstronautas.setText(String.valueOf(tripulada.getCantidadAstronautas()));
        } else if (mision instanceof MisionNoTripulada noTripulada) {
            tipoMision.setValue("No Tripulada");
            tipoDispositivo.setValue(noTripulada.getTipoDispositivo());
        }
        actualizarCamposPorTipo();
    } else {
        txtId.setDisable(false);
    }
}

    public boolean isConfirmado() {
        return confirmado;
    }

    public void setConfirmado(boolean confirmado) {
        this.confirmado = confirmado;
    }
    
    
    
    private MisionEspacial mision;
    private boolean confirmado = false;

    private void actualizarCamposPorTipo() {
    boolean esTripulada = "Tripulada".equals(tipoMision.getValue());
    if (txtAstronautas != null) {
        txtAstronautas.setDisable(!esTripulada);
    }
    if (tipoDispositivo != null) {
        tipoDispositivo.setDisable(esTripulada);
    }
}
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        tipoMision.getItems().setAll("Tripulada","No Tripulada");
        tipoDispositivo.getItems().setAll(TipoDispositivo.values());
        tipoMision.setOnAction(e -> actualizarCamposPorTipo());
        tipoMision.setValue("Tripulada");
        if(!tipoDispositivo.getItems().isEmpty()){
            tipoDispositivo.setValue(TipoDispositivo.SATELITE);
        }
        actualizarCamposPorTipo();
    }
    @FXML
    public void guardar(ActionEvent event) {
    try {
        int id = Integer.parseInt(txtId.getText().trim());
        String nombre = txtNombre.getText().trim();
        String destino = txtDestino.getText().trim();
        double presupuesto = Double.parseDouble(txtPresupuesto.getText().trim());
        int duracion = Integer.parseInt(txtDuracion.getText().trim());
        AgenciaEspacial agencia = cmbAgencia.getValue();
        String tipo = tipoMision.getValue();

        if (id <= 0 || nombre.isEmpty() || destino.isEmpty()) {
            mostrarError("Complete un ID válido (mayor a 0), nombre y destino.");
            return;
        }
        if (presupuesto <= 0 || duracion <= 0) {
            mostrarError("El presupuesto y la duración deben ser mayores a 0.");
            return;
        }
        if (agencia == null) {
            mostrarError("Seleccione una agencia espacial.");
            return;
        }
        if (tipo == null) {
            mostrarError("Seleccione el tipo de misión.");
            return;
        }

        if ("Tripulada".equals(tipo)) {
            int astronautas = Integer.parseInt(txtAstronautas.getText().trim());
            if (astronautas <= 0) {
                mostrarError("La cantidad de astronautas debe ser mayor a 0.");
                return;
            }
            if (this.mision == null) {
                this.mision = new MisionTripulada(id, nombre, destino, presupuesto, duracion, agencia, astronautas);
            } else {
                this.mision.setNombre(nombre);
                this.mision.setDestino(destino);
                this.mision.setPresupuesto(presupuesto);
                this.mision.setDuracionEstimadaDias(duracion);
                this.mision.setAgencia(agencia);
                if (this.mision instanceof MisionTripulada tripulada) {
                    tripulada.setCantidadAstronautas(astronautas);
                }
            }
        } else {
            TipoDispositivo dispositivo = tipoDispositivo.getValue();
            if (dispositivo == null) {
                mostrarError("Seleccione el tipo de dispositivo.");
                return;
            }
            if (this.mision == null) {
                this.mision = new MisionNoTripulada(id, nombre, destino, presupuesto, duracion, agencia, dispositivo);
            } else {
                this.mision.setNombre(nombre);
                this.mision.setDestino(destino);
                this.mision.setPresupuesto(presupuesto);
                this.mision.setDuracionEstimadaDias(duracion);
                this.mision.setAgencia(agencia);
                if (this.mision instanceof MisionNoTripulada noTripulada) {
                    noTripulada.setTipoDispositivo(dispositivo);
                }
            }
        }

        this.confirmado = true;
        cerrarVentana();
    } catch (NumberFormatException e) {
        mostrarError("Verifique que ID, presupuesto, duración y cantidad de astronautas sean números válidos.");
    }
    }
    @FXML
    private void cancelar(ActionEvent event) {
        this.confirmado = false;
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtNombre.getScene().getWindow();
        stage.close();
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error de validación");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
