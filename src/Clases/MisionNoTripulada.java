/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;
import Enums.TipoDispositivo;
/**
 *
 * @author Matias
 */
public class MisionNoTripulada extends MisionEspacial{
    private TipoDispositivo tipoDispositivo;
    
    public MisionNoTripulada(){};

    public MisionNoTripulada(int idMision, String nombre, String destino, double presupuesto, int duracionEstimadaDias, AgenciaEspacial agencia) {
        super(idMision, nombre, destino, presupuesto, duracionEstimadaDias, agencia);
        this.tipoDispositivo = tipoDispositivo;
    }

    public TipoDispositivo getTipoDispositivo() {
        return tipoDispositivo;
    }

    public void setTipoDispositivo(TipoDispositivo tipoDispositivo) {
        this.tipoDispositivo = tipoDispositivo;
    }

    
    @Override
    public String getTipoMision(){
        return "No Tripulada";
    }
    
    @Override
    public String getDetalleMision(){
        return tipoDispositivo.toString();
    }
}