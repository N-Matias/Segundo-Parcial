/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;
import java.util.*;
import Excepciones.*;
import Interfaces.*;
import com.google.gson.reflect.TypeToken;
import java.io.*;
/**
 *
 * @author Matias
 */
public class GestorMisiones {
    private List<AgenciaEspacial> agencias = new ArrayList<>();
    private List<MisionEspacial> misiones = new ArrayList<>();
    private IRepositorio<AgenciaEspacial> repoAgencias = new RepositorioJson<>("agencias.json",new TypeToken<ArrayList<AgenciaEspacial>>() {}.getType());
    private IRepositorio<MisionEspacial> repoMisiones = new RepositorioBinario<>("misiones.bin");
    
    public void cargar() throws IOException{
        agencias = repoAgencias.cargar();
        misiones = repoMisiones.cargar();
    }

    public List<AgenciaEspacial> getAgencias() {
        return agencias;
    }

    public List<MisionEspacial> getMisiones() {
        return misiones;
    }
    
    public void agregar(MisionEspacial mE) throws Exception{
        if(misiones.contains(mE)){
            throw new MisionDuplicadaException("Mision ID Duplicada.");
        }
        else{
            misiones.add(mE);
            repoMisiones.guardar(misiones);
        }
    }
    public void modificar(int indice, MisionEspacial mE) throws Exception{
        misiones.set(indice, mE);
        repoMisiones.guardar(misiones);
    }
    
    public void eliminar(MisionEspacial mE) throws Exception{
        misiones.remove(mE);
        repoMisiones.guardar(misiones);
    }
    
    public void exportarTxtAltoPresupuesto() throws Exception{
        try(PrintWriter aP = new PrintWriter("alto_presupuesto.txt")){
            for(MisionEspacial mE : misiones){
                if(mE.getPresupuesto()>100) aP.println(mE);
            }
        }
    }
    
    public String leerTxt() throws IOException{
        File f = new File("alto_presupuesto.txt");
        String texto;
        if (!f.exists() ){
            texto = "El archivo no existe.";
        }          
        else{
            texto = "";
            try(Scanner sc = new Scanner(f)){
                while(sc.hasNextLine()){
                texto += sc.nextLine() + "\n";
                }
            }
        }
        return texto;
    }
    
    public double presupuestoTotal(){
        double total = 0;
        for(MisionEspacial mE : misiones){
            total += mE.getPresupuesto();
    
    }
        return total;
}}
