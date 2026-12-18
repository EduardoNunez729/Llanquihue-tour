/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import data.GestorServicios;
import interfaces.Registrable;
import model.*;
import utils.RutInvalidoException;

import java.util.List;
import java.util.Scanner;

/**
 * Menú de consola para interactuar con el sistema de Llanquihue Tour.
 */
public class Menu {
    private final GestorServicios gestor;
    private final Scanner scanner = new Scanner(System.in);

    public Menu(GestorServicios gestor) {
        this.gestor = gestor;
    }

    public void iniciar() {
        int opcion;
        do {
            mostrarOpciones();
            opcion = leerEntero("Seleccione una opción: ");
            System.out.println();
            switch (opcion) {
                case 1: gestor.mostrarTodosLosServicios(); break;
                case 2: mostrarLista(gestor.getClientes()); break;
                case 3: mostrarLista(gestor.getGuias()); break;
                case 4: mostrarLista(gestor.getProveedores()); break;
                case 5: listarPaquetes(); break;
                case 6: mostrarLista(gestor.getReservas()); break;
                case 7: buscarCliente(); break;
                case 8: registrarCliente(); break;
                case 9: crearReserva(); break;
                case 0: System.out.println("Gracias por usar el sistema de Llanquihue Tour."); break;
                default: System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void mostrarOpciones() {
        System.out.println("\n===== LLANQUIHUE TOUR =====");
        System.out.println("1. Resumen general");
        System.out.println("2. Listar clientes");
        System.out.println("3. Listar guías");
        System.out.println("4. Listar proveedores");
        System.out.println("5. Listar paquetes (con filtro por precio)");
        System.out.println("6. Listar reservas");
        System.out.println("7. Buscar cliente por RUT");
        System.out.println("8. Registrar nuevo cliente");
        System.out.println("9. Crear reserva");
        System.out.println("0. Salir");
    }

    // Polimorfismo: sirve para clientes, guías, paquetes, reservas, etc.
    private void mostrarLista(List<? extends Registrable> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay datos para mostrar.");
            return;
        }
        for (Registrable r : lista) {
            r.mostrarDatos();
        }
    }

    private void listarPaquetes() {
        int max = leerEntero("Precio máximo por persona (0 para ver todos): ");
        if (max <= 0) {
            max = Integer.MAX_VALUE;
        }
        mostrarLista(gestor.filtrarPaquetesPorPrecioMaximo(max));
    }

    private void buscarCliente() {
        String rut = leerTexto("RUT del cliente (ej. 54896748-1): ");
        Cliente c = gestor.buscarClientePorRut(rut);
        if (c != null) {
            c.mostrarDatos();
        } else {
            System.out.println("No existe un cliente con ese RUT.");
        }
    }

    private void registrarCliente() {
        String nombre = leerTexto("Nombre: ");
        String rutTexto = leerTexto("RUT (ej. 12345678-5): ");

        Rut rut;
        try {
            rut = new Rut(rutTexto);
        } catch (RutInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        String calle = leerTexto("Calle: ");
        int numero = leerEntero("Número: ");
        String comuna = leerTexto("Comuna: ");
        String region = leerTexto("Región: ");
        String telefono = leerTexto("Teléfono: ");
        String correo = leerTexto("Correo: ");
        String tipo = leerTexto("Tipo de cliente (Nacional/Extranjero): ");

        Cliente nuevo = new Cliente(nombre, rut, new Direccion(calle, numero, comuna, region),
                telefono, correo, tipo);

        if (gestor.agregarCliente(nuevo)) {
            nuevo.registrar();
        } else {
            System.out.println("Ya existe un cliente con ese RUT.");
        }
    }

    private void crearReserva() {
        mostrarLista(gestor.getPaquetes());

        String rut = leerTexto("\nRUT del cliente: ");
        if (gestor.buscarClientePorRut(rut) == null) {
            System.out.println("No existe un cliente con ese RUT. Regístrelo primero (opción 8).");
            return;
        }

        String codigo = leerTexto("Código del paquete (ej. P001): ").toUpperCase();
        if (gestor.buscarPaquetePorCodigo(codigo) == null) {
            System.out.println("No existe ese paquete.");
            return;
        }

        String fecha = leerTexto("Fecha (AAAA-MM-DD): ");
        int personas = leerEntero("Cantidad de personas: ");

        Reserva reserva = gestor.crearReserva(rut, codigo, fecha, personas);
        if (reserva != null) {
            reserva.registrar();
            reserva.mostrarDatos();
        } else {
            System.out.println("No se pudo crear la reserva: no hay cupos suficientes.");
        }
    }

    // ---------- Lectura segura de datos ----------

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    private int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(mensaje));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
            }
        }
    }
}