/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Guia extends Persona {
    private String idioma;
    private String especialidad;

    public Guia(String nombre, Rut rut, Direccion direccion, String telefono,
                String correo, String idioma, String especialidad) {
        super(nombre, rut, direccion, telefono, correo);
        this.idioma = idioma;
        this.especialidad = especialidad;
    }

    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    @Override
    public void mostrarDatos() {
        System.out.println("[GUÍA] " + this);
    }

    @Override
    public String toString() {
        return super.toString() + " | Idioma: " + idioma + " | Especialidad: " + especialidad;
    }
}