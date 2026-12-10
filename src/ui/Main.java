/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ui;

import data.GestorEntidades;
import model.*;
import javax.swing.JOptionPane;

/**
 *
 * @author enune
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        GestorEntidades gestor = new GestorEntidades();
        boolean salir = false;

        while (!salir) {
            String menu = "--- LLANQUIHUE TOUR - REGISTRO ---\n" +
                          "1. Registrar Guía\n" +
                          "2. Registrar Vehículo\n" +
                          "3. Mostrar Reporte\n" +
                          "4. Salir";
            
            String opcion = JOptionPane.showInputDialog(menu);
            
            if (opcion == null || opcion.equals("4")) break;

            switch (opcion) {
                case "1":
                    String idG = JOptionPane.showInputDialog("ID del Guía:");
                    String nomG = JOptionPane.showInputDialog("Nombre:");
                    String lang = JOptionPane.showInputDialog("Idioma:");
                    gestor.agregarEntidad(new GuiaTuristico(idG, nomG, lang));
                    break;
                case "2":
                    String idV = JOptionPane.showInputDialog("ID del Vehículo:");
                    String modV = JOptionPane.showInputDialog("Modelo:");
                    String patV = JOptionPane.showInputDialog("Patente:");
                    gestor.agregarEntidad(new Vehiculo(idV, modV, patV));
                    break;
                case "3":
                    StringBuilder reporte = new StringBuilder("Entidades Registradas:\n");
                    for (Registrable r : gestor.getLista()) {
                        reporte.append(r.toString()).append("\n"); 
                    }
                    JOptionPane.showMessageDialog(null, reporte.toString());
                    gestor.listarTodo(); 
                    break;
            }
        }
    }}