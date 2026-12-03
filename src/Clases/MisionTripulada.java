/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.io.Serializable;

/**
 *
 * @author Matias
 */
public class MisionTripulada extends MisionEspacial implements Serializable{
    private int cantidadAstronautas;
    
    public MisionTripulada(){};

    public MisionTripulada(int idMision, String nombre, String destino, double presupuesto, int duracionEstimadaDias, AgenciaEspacial agencia, int cantidadAstronautas) {
        super(idMision, nombre, destino, presupuesto, duracionEstimadaDias, agencia);
        this.cantidadAstronautas = cantidadAstronautas;
    }

    public int getCantidadAstronautas() {
        return cantidadAstronautas;
    }

    public void setCantidadAstronautas(int cantidadAstronautas) {
        this.cantidadAstronautas = cantidadAstronautas;
    }
    
    @Override
    public String getTipoMision(){
        return "Tripulada";
    }
    
    @Override
    public String getDetalleMision(){
        return "Astronautas: " + cantidadAstronautas;
    }
}
