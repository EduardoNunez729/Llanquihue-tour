/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import utils.RutInvalidoException;

public class Rut {
    private int numero;
    private char dv;

    // Recibe el RUT como texto, por ejemplo "12345678-5"
    public Rut(String rutTexto) throws RutInvalidoException {
        if (rutTexto == null || !rutTexto.matches("\\d{1,8}-[0-9kK]")) {
            throw new RutInvalidoException("Formato de RUT inválido: " + rutTexto);
        }
        String[] partes = rutTexto.split("-");
        this.numero = Integer.parseInt(partes[0]);
        this.dv = Character.toUpperCase(partes[1].charAt(0));

        if (this.dv != calcularDv(this.numero)) {
            throw new RutInvalidoException("Dígito verificador incorrecto: " + rutTexto);
        }
    }

    // Algoritmo módulo 11
    private static char calcularDv(int numero) {
        int suma = 0;
        int factor = 2;
        while (numero > 0) {
            suma += (numero % 10) * factor;
            numero /= 10;
            factor = (factor == 7) ? 2 : factor + 1;
        }
        int resultado = 11 - (suma % 11);
        if (resultado == 11) return '0';
        if (resultado == 10) return 'K';
        return (char) ('0' + resultado);
    }

    public int getNumero() { return numero; }
    public char getDv() { return dv; }

    @Override
    public String toString() {
        return numero + "-" + dv;
    }
}