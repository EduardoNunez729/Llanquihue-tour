package app;

import data.GestorServicios;

/**
 * Punto de entrada del sistema de gestión de Llanquihue Tour.
 */
public class Main {
    public static void main(String[] args) {
        GestorServicios gestor = new GestorServicios();
        new Menu(gestor).iniciar();
    }
}