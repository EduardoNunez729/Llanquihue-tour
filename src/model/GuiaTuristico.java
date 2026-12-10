/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author enune
 */
public class GuiaTuristico extends RecursoAgencia implements Registrable{
    private String idioma;

    public GuiaTuristico(String id, String nombre, String idioma) {
        super(id, nombre);
        this.idioma = idioma;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("[GUÍA] ID: " + id + " | Nombre: " + nombre + " | Idioma: " + idioma);
    }
    @Override
    public String toString (){
        return "[GUÍA] ID: " + id + " | Nombre: " + nombre + " | Idioma: " + idioma;
    }
    
}