/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Matias
 */
public class MisionTripulada extends MisionEspacial{
    private int cantidadAstronautas;
    
    public MisionTripulada(){};

    public MisionTripulada(int idMision, String nombre, String destino, double presupuesto, int duracionEstimadaDias, AgenciaEspacial agencia) {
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
