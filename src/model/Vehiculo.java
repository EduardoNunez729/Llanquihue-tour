/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author enune
 */
public class Vehiculo extends RecursoAgencia implements Registrable{
    private String patente;

    public Vehiculo(String id, String nombre, String patente) {
        super(id, nombre);
        this.patente = patente;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("[VEHÍCULO] ID: " + id + " | Modelo: " + nombre + " | Patente: " + patente);
    }
    
     @Override
    public String toString (){
        return "[VEHÍCULO] ID: " + id + " | Modelo: " + nombre + " | Patente: " + patente;
}}