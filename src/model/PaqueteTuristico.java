/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import interfaces.Registrable;

/**
 * Paquete turístico ofrecido por la agencia. Contiene (composición) un guía responsable.
 */
public class PaqueteTuristico implements Registrable {
    private String codigo;
    private String nombre;
    private String descripcion;
    private int precio;        // en pesos chilenos, por persona
    private int duracionDias;
    private Guia guia;         // composición
    private int cupos;

    public PaqueteTuristico(String codigo, String nombre, String descripcion,
                            int precio, int duracionDias, Guia guia, int cupos) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.duracionDias = duracionDias;
        this.guia = guia;
        this.cupos = cupos;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public int getPrecio() { return precio; }
    public void setPrecio(int precio) { this.precio = precio; }
    public int getDuracionDias() { return duracionDias; }
    public Guia getGuia() { return guia; }
    public int getCupos() { return cupos; }

    /**
     * Descuenta cupos si hay disponibilidad. Evita las sobreventas.
     * @return true si se pudo reservar, false si no hay cupos suficientes
     */
    public boolean reservarCupos(int cantidad) {
        if (cantidad <= 0 || cantidad > cupos) {
            return false;
        }
        cupos -= cantidad;
        return true;
    }

    @Override
    public void registrar() {
        System.out.println("Paquete registrado: " + nombre);
    }

    @Override
    public void mostrarDatos() {
        System.out.println("[PAQUETE] " + this);
    }

    @Override
    public String toString() {
        return codigo + " | " + nombre + " | $" + precio + " | " + duracionDias
                + " día(s) | Cupos: " + cupos + " | Guía: " + guia.getNombre();
    }
}