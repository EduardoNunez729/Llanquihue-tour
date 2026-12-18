/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import model.*;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Clase utilitaria que lee archivos .txt (campos separados por ';')
 * y los convierte en objetos del modelo.
 */
public class LectorArchivos {

    // Lee un archivo y devuelve las filas válidas ya separadas en columnas
    private static List<String[]> leerFilas(String ruta, int columnasEsperadas) {
        List<String[]> filas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(ruta), StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty() || linea.startsWith("#")) {
                    continue; // se ignoran líneas vacías y comentarios
                }
                String[] columnas = linea.split(";");
                if (columnas.length != columnasEsperadas) {
                    System.out.println("Línea omitida (formato incorrecto) en " + ruta + ": " + linea);
                    continue;
                }
                filas.add(columnas);
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo " + ruta + ": " + e.getMessage());
        }
        return filas;
    }

    public static List<Cliente> leerClientes(String ruta) {
        List<Cliente> lista = new ArrayList<>();
        for (String[] c : leerFilas(ruta, 9)) {
            try {
                Direccion dir = new Direccion(c[2], Integer.parseInt(c[3]), c[4], c[5]);
                lista.add(new Cliente(c[0], new Rut(c[1]), dir, c[6], c[7], c[8]));
            } catch (RutInvalidoException | NumberFormatException e) {
                System.out.println("Cliente omitido (" + c[0] + "): " + e.getMessage());
            }
        }
        return lista;
    }

    public static List<Guia> leerGuias(String ruta) {
        List<Guia> lista = new ArrayList<>();
        for (String[] c : leerFilas(ruta, 10)) {
            try {
                Direccion dir = new Direccion(c[2], Integer.parseInt(c[3]), c[4], c[5]);
                lista.add(new Guia(c[0], new Rut(c[1]), dir, c[6], c[7], c[8], c[9]));
            } catch (RutInvalidoException | NumberFormatException e) {
                System.out.println("Guía omitido (" + c[0] + "): " + e.getMessage());
            }
        }
        return lista;
    }

    public static List<Proveedor> leerProveedores(String ruta) {
        List<Proveedor> lista = new ArrayList<>();
        for (String[] c : leerFilas(ruta, 9)) {
            try {
                Direccion dir = new Direccion(c[2], Integer.parseInt(c[3]), c[4], c[5]);
                lista.add(new Proveedor(c[0], new Rut(c[1]), dir, c[6], c[7], c[8]));
            } catch (RutInvalidoException | NumberFormatException e) {
                System.out.println("Proveedor omitido (" + c[0] + "): " + e.getMessage());
            }
        }
        return lista;
    }

    // Necesita el mapa de guías (por RUT) para asociar cada paquete a su guía
    public static List<PaqueteTuristico> leerPaquetes(String ruta, Map<String, Guia> guiasPorRut) {
        List<PaqueteTuristico> lista = new ArrayList<>();
        for (String[] c : leerFilas(ruta, 7)) {
            try {
                Guia guia = guiasPorRut.get(c[5]);
                if (guia == null) {
                    System.out.println("Paquete omitido (" + c[0] + "): no existe el guía " + c[5]);
                    continue;
                }
                lista.add(new PaqueteTuristico(c[0], c[1], c[2], Integer.parseInt(c[3]),
                        Integer.parseInt(c[4]), guia, Integer.parseInt(c[6])));
            } catch (NumberFormatException e) {
                System.out.println("Paquete omitido (" + c[0] + "): número inválido");
            }
        }
        return lista;
    }

    // Necesita clientes y paquetes ya cargados para armar cada reserva
    public static List<Reserva> leerReservas(String ruta, Map<String, Cliente> clientesPorRut,
                                             Map<String, PaqueteTuristico> paquetesPorCodigo) {
        List<Reserva> lista = new ArrayList<>();
        for (String[] c : leerFilas(ruta, 5)) {
            try {
                Cliente cliente = clientesPorRut.get(c[1]);
                PaqueteTuristico paquete = paquetesPorCodigo.get(c[2]);
                int personas = Integer.parseInt(c[4]);
                if (cliente == null || paquete == null) {
                    System.out.println("Reserva omitida (" + c[0] + "): cliente o paquete inexistente");
                } else if (!paquete.reservarCupos(personas)) {
                    System.out.println("Reserva omitida (" + c[0] + "): no hay cupos suficientes en " + paquete.getNombre());
                } else {
                    lista.add(new Reserva(c[0], cliente, paquete, c[3], personas));
                }
            } catch (NumberFormatException e) {
                System.out.println("Reserva omitida (" + c[0] + "): cantidad inválida");
            }
        }
        return lista;
    }
}