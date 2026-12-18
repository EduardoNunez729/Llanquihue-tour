/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Cliente extends Persona {
    private String tipoCliente; // por ejemplo: "Nacional" o "Extranjero"

    public Cliente(String nombre, Rut rut, Direccion direccion, String telefono,
                   String correo, String tipoCliente) {
        super(nombre, rut, direccion, telefono, correo);
        this.tipoCliente = tipoCliente;
    }

    public String getTipoCliente() { return tipoCliente; }
    public void setTipoCliente(String tipoCliente) { this.tipoCliente = tipoCliente; }

    @Override
    public void mostrarDatos() {
        System.out.println("[CLIENTE] " + this);
    }

    @Override
    public String toString() {
        return super.toString() + " | Tipo: " + tipoCliente;
    }
}