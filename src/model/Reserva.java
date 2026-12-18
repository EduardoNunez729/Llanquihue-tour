/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import interfaces.Registrable;

/**
 * Reserva de un cliente para un paquete turístico.
 */
public class Reserva implements Registrable {
    private String codigo;
    private Cliente cliente;            // composición
    private PaqueteTuristico paquete;   // composición
    private String fecha;
    private int cantidadPersonas;

    public Reserva(String codigo, Cliente cliente, PaqueteTuristico paquete,
                   String fecha, int cantidadPersonas) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.paquete = paquete;
        this.fecha = fecha;
        this.cantidadPersonas = cantidadPersonas;
    }

    public String getCodigo() { return codigo; }
    public Cliente getCliente() { return cliente; }
    public PaqueteTuristico getPaquete() { return paquete; }
    public String getFecha() { return fecha; }
    public int getCantidadPersonas() { return cantidadPersonas; }

    public int calcularTotal() {
        return paquete.getPrecio() * cantidadPersonas;
    }

    @Override
    public void registrar() {
        System.out.println("Reserva " + codigo + " registrada para " + cliente.getNombre());
    }

    @Override
    public void mostrarDatos() {
        System.out.println("[RESERVA] " + this);
    }

    @Override
    public String toString() {
        return codigo + " | Cliente: " + cliente.getNombre() + " | Paquete: " + paquete.getNombre()
                + " | Fecha: " + fecha + " | Personas: " + cantidadPersonas
                + " | Total: $" + calcularTotal();
    }
}