/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Enums;

/**
 *
 * @author Matias
 */
public enum TipoDispositivo {
    SATELITE("Satelite"),
    SONDA_ESPACIAL("Sonda espacial"),
    ROVER("Rover");
    
    private final String descripcion;
    
    TipoDispositivo(String descripcion){
        this.descripcion = descripcion;
}

    @Override
    public String toString() {
        return descripcion; 
    }
    
}
