/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;
import Interfaces.IRepositorio;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Matias
 */
public class RepositorioBinario<T> implements IRepositorio<T> {
    private final String rutaArchivo;
   

    public RepositorioBinario(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        
    }

    @Override
    public void guardar(List<T> elementos) throws IOException {
        try (ObjectOutputStream auxiliar = new ObjectOutputStream(new FileOutputStream(rutaArchivo))){
                auxiliar.writeObject(new ArrayList<>(elementos));}
    }

    @Override
    public List<T> cargar() throws IOException {
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream auxiliar = new ObjectInputStream(new FileInputStream(archivo))){
            return (List<T>) auxiliar.readObject();}
        catch(ClassNotFoundException a){
            throw new IOException("Error", a);
        }
    }
}   

