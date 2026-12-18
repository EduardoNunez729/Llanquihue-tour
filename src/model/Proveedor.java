/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Proveedor extends Persona {
    private String tipoServicio; // transporte, alojamiento, etc.

    public Proveedor(String nombre, Rut rut, Direccion direccion, String telefono,
                     String correo, String tipoServicio) {
        super(nombre, rut, direccion, telefono, correo);
        this.tipoServicio = tipoServicio;
    }

    public String getTipoServicio() { return tipoServicio; }
    public void setTipoServicio(String tipoServicio) { this.tipoServicio = tipoServicio; }

    @Override
    public void mostrarDatos() {
        System.out.println("[PROVEEDOR] " + this);
    }

    @Override
    public String toString() {
        return super.toString() + " | Servicio: " + tipoServicio;
    }
}