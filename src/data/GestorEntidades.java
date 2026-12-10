/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

import model.Registrable;
import model.GuiaTuristico;
import java.util.ArrayList;

/**
 *
 * @author enune
 */
public class GestorEntidades {
    
    private ArrayList<Registrable> listaEntidades = new ArrayList<>();

    public void agregarEntidad(Registrable entidad) {
        listaEntidades.add(entidad);
    }

    public void listarTodo() {
        for (Registrable r : listaEntidades) {
            
            if (r instanceof GuiaTuristico) {
                System.out.print("-> Recurso Humano: ");
            }
            r.mostrarResumen(); 
        }
    }
    
    public ArrayList<Registrable> getLista() { return listaEntidades; }
}
