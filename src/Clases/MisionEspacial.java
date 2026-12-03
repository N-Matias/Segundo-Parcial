/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;
import java.util.*;
import java.io.Serializable;

/**
 *
 * @author Matias
 */
public abstract class MisionEspacial implements Serializable{
    private int idMision;
    private String nombre;
    private String destino;
    private double presupuesto;
    private int duracionEstimadaDias;
    private AgenciaEspacial agencia;
    
    public MisionEspacial(){}

    public MisionEspacial(int idMision, String nombre, String destino, double presupuesto, int duracionEstimadaDias, AgenciaEspacial agencia) {
        this.idMision = idMision;
        this.nombre = nombre;
        this.destino = destino;
        this.presupuesto = presupuesto;
        this.duracionEstimadaDias = duracionEstimadaDias;
        this.agencia = agencia;
    }

    public int getIdMision() {
        return idMision;
    }

    public void setIdMision(int idMision) {
        this.idMision = idMision;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(double presupuesto) {
        this.presupuesto = presupuesto;
    }

    public int getDuracionEstimadaDias() {
        return duracionEstimadaDias;
    }

    public void setDuracionEstimadaDias(int duracionEstimadaDias) {
        this.duracionEstimadaDias = duracionEstimadaDias;
    }

    public AgenciaEspacial getAgencia() {
        return agencia;
    }

    public void setAgencia(AgenciaEspacial agencia) {
        this.agencia = agencia;
    }

    public abstract String getTipoMision();
    public abstract String getDetalleMision();
    
    
    @Override
    public String toString() {
        String nombreAgencia = "Sin Agencia";
        if(agencia.getNombre()!=null){
            nombreAgencia = agencia.getNombre();}
        return "ID de la mision: " + idMision + ". Nombre: "+ nombre + ". Destino: " + destino + ". Agencia: " + nombreAgencia;
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(!(obj instanceof MisionEspacial)) return false;
        MisionEspacial auxiliar = (MisionEspacial) obj;
        return idMision == auxiliar.idMision;
    }
    

    @Override
    public int hashCode() {
        return Objects.hash(idMision); 
    }
    
    
}
