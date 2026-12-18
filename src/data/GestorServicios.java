/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

import interfaces.Registrable;
import model.*;
import utils.LectorArchivos;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Administra las colecciones del sistema y ofrece las operaciones principales.
 */
public class GestorServicios {
    private static final String CARPETA = "datos/";

    private Map<String, Cliente> clientes = new LinkedHashMap<>();            // clave: RUT
    private Map<String, Guia> guias = new LinkedHashMap<>();                  // clave: RUT
    private List<Proveedor> proveedores = new ArrayList<>();
    private Map<String, PaqueteTuristico> paquetes = new LinkedHashMap<>();   // clave: código
    private List<Reserva> reservas = new ArrayList<>();

    public GestorServicios() {
        cargarDatos();
    }

    private void cargarDatos() {
        for (Cliente c : LectorArchivos.leerClientes(CARPETA + "clientes.txt")) {
            clientes.put(c.getRut().toString(), c);
        }
        for (Guia g : LectorArchivos.leerGuias(CARPETA + "guias.txt")) {
            guias.put(g.getRut().toString(), g);
        }
        proveedores.addAll(LectorArchivos.leerProveedores(CARPETA + "proveedores.txt"));

        for (PaqueteTuristico p : LectorArchivos.leerPaquetes(CARPETA + "paquetes.txt", guias)) {
            paquetes.put(p.getCodigo(), p);
        }
        reservas.addAll(LectorArchivos.leerReservas(CARPETA + "reservas.txt", clientes, paquetes));
    }

    // ---------- Agregar ----------

    /** Agrega un cliente nuevo; evita duplicados usando el RUT como clave. */
    public boolean agregarCliente(Cliente cliente) {
        String clave = cliente.getRut().toString();
        if (clientes.containsKey(clave)) {
            return false;
        }
        clientes.put(clave, cliente);
        return true;
    }

    /** Crea una reserva validando cliente, paquete y cupos. Devuelve null si no se pudo. */
    public Reserva crearReserva(String rutCliente, String codigoPaquete, String fecha, int personas) {
        Cliente cliente = buscarClientePorRut(rutCliente);
        PaqueteTuristico paquete = paquetes.get(codigoPaquete);
        if (cliente == null || paquete == null || !paquete.reservarCupos(personas)) {
            return null;
        }
        Reserva reserva = new Reserva(String.format("R%03d", reservas.size() + 1),
                cliente, paquete, fecha, personas);
        reservas.add(reserva);
        return reserva;
    }

    // ---------- Buscar y filtrar ----------

    public Cliente buscarClientePorRut(String rut) {
        return clientes.get(rut);
    }

    public List<PaqueteTuristico> filtrarPaquetesPorPrecioMaximo(int precioMaximo) {
        List<PaqueteTuristico> resultado = new ArrayList<>();
        for (PaqueteTuristico p : paquetes.values()) {
            if (p.getPrecio() <= precioMaximo) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public List<Guia> filtrarGuiasPorIdioma(String idioma) {
        List<Guia> resultado = new ArrayList<>();
        for (Guia g : guias.values()) {
            if (g.getIdioma().equalsIgnoreCase(idioma)) {
                resultado.add(g);
            }
        }
        return resultado;
    }
    // ---------- Consultas para el menú ----------

    public List<Cliente> getClientes() { return new ArrayList<>(clientes.values()); }
    public List<Guia> getGuias() { return new ArrayList<>(guias.values()); }
    public List<Proveedor> getProveedores() { return new ArrayList<>(proveedores); }
    public List<PaqueteTuristico> getPaquetes() { return new ArrayList<>(paquetes.values()); }
    public List<Reserva> getReservas() { return new ArrayList<>(reservas); }

    public PaqueteTuristico buscarPaquetePorCodigo(String codigo) {
        return paquetes.get(codigo);
    }
    
    
    // ---------- Mostrar ----------

    /** Lista polimórfica con todas las entidades registrables del sistema. */
    public List<Registrable> obtenerRegistrables() {
        List<Registrable> todos = new ArrayList<>();
        todos.addAll(clientes.values());
        todos.addAll(guias.values());
        todos.addAll(proveedores);
        todos.addAll(paquetes.values());
        todos.addAll(reservas);
        return todos;
    }

    public void mostrarTodosLosServicios() {
        int nPersonas = 0;
        int nPaquetes = 0;
        int nReservas = 0;

        System.out.println("===== DATOS DE LLANQUIHUE TOUR =====");
        for (Registrable r : obtenerRegistrables()) {
            r.mostrarDatos(); // polimorfismo: cada clase muestra lo suyo

            if (r instanceof Persona) {
                nPersonas++;
            } else if (r instanceof PaqueteTuristico) {
                nPaquetes++;
            } else if (r instanceof Reserva) {
                nReservas++;
            }
        }
        System.out.println("-------------------------------------");
        System.out.println("Personas: " + nPersonas + " | Paquetes: " + nPaquetes
                + " | Reservas: " + nReservas);
    }
}