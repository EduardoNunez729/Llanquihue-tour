/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import interfaces.Registrable;

public abstract class Persona implements Registrable {
    private String nombre;
    private Rut rut;               // composición
    private Direccion direccion;   // composición
    private String telefono;
    private String correo;

    public Persona(String nombre, Rut rut, Direccion direccion, String telefono, String correo) {
        this.nombre = nombre;
        this.rut = rut;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
    }

    // Sobrecarga de constructor: persona sin dirección registrada
    public Persona(String nombre, Rut rut, String telefono, String correo) {
        this(nombre, rut, null, telefono, correo);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Rut getRut() { return rut; }
    public void setRut(Rut rut) { this.rut = rut; }
    public Direccion getDireccion() { return direccion; }
    public void setDireccion(Direccion direccion) { this.direccion = direccion; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    @Override
    public void registrar() {
        System.out.println("Registrando a " + nombre + " (RUT " + rut + ")");
    }

    @Override
    public void mostrarDatos() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " | RUT: " + rut + " | Tel: " + telefono
                + " | Correo: " + correo + " | Dirección: "
                + (direccion != null ? direccion : "sin dirección");
    }
}
