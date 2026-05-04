/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_boletos;

/**
 *
 * @author gutie
 */

import java.util.*;
import java.io.*;

public class GestorEstadio {
    //estructuras de datos principales
    private HashMap<String, Double> mapaPrecios;
    private LinkedList<Boleto> listaBoletos;
    private Queue<ReporteVenta> colaReportes; 
    
    //mapa que guarda una matriz para cada zona
    private HashMap<String, boolean[][]> zonasEstadio;

    public GestorEstadio() {
        this.mapaPrecios = new HashMap<>();
        this.listaBoletos = new LinkedList<>();
        this.colaReportes = new LinkedList<>();
        this.zonasEstadio = new HashMap<>();
        
        //Configuración de Precios
        mapaPrecios.put("VIP", 1500.0);
        mapaPrecios.put("Preferencial", 800.0);
        mapaPrecios.put("General", 400.0);

        //definición de Zonas y Cantidad de Asientos (Filas x Columnas)
        //se puede cambiar
        zonasEstadio.put("VIP", new boolean[5][10]);
        zonasEstadio.put("Preferencial", new boolean[10][15]);
        zonasEstadio.put("General", new boolean[20][20]);
    }

    //lógica modificada para comprar por zona
    public boolean comprarAsiento(String categoria, int fila, int col) {
        //verificar si la zona existe
        if (!zonasEstadio.containsKey(categoria)) {
            System.out.println("Error: La categoría " + categoria + " no existe.");
        }

        boolean[][] matrizZona = zonasEstadio.get(categoria);

        //validación: El asiento debe estar dentro de los límites de esa zona
        if (fila < 0 || fila >= matrizZona.length || col < 0 || col >= matrizZona[0].length) {
            System.out.println("Error: El asiento F" + fila + "-C" + col + " no existe en la zona " + categoria);
            return false;
        }

        //validación: Asientos no duplicados (usando la matriz de la zona)
        if (matrizZona[fila][col]) {
            System.out.println("Error: El asiento en " + categoria + " ya está ocupado.");
            return false;
        }

        //proceso de compra
        double precio = mapaPrecios.get(categoria);
        String idBoleto = "BOL-" + categoria.substring(0, 1) + fila + col;
        String numAsiento = categoria + "-F" + fila + "-C" + col;

        Boleto nuevoBoleto = new Boleto(idBoleto, categoria, precio, numAsiento);
        nuevoBoleto.setEstado(false); 
        listaBoletos.add(nuevoBoleto);

        //marcar ocupado en la matriz específica de la zona
        matrizZona[fila][col] = true;

        //encolar reporte (FIFO)
        colaReportes.add(new ReporteVenta(categoria, 1, precio, numAsiento));

        System.out.println("Venta confirmada: " + numAsiento);
        return true;
    }

    //método para consultar disponibilidad total por zona
    public int contarDisponibles(String categoria) {
        if (!zonasEstadio.containsKey(categoria)) return 0;
        
        boolean[][] matriz = zonasEstadio.get(categoria);
        int disponibles = 0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (!matriz[i][j]) disponibles++;
            }
        }
        return disponibles;
    }
    
    //reporte txt
    public void finalizarDiaYGuardarReportes() {
        String fecha = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("ddMMyyyy"));
        String nombreArchivo = "reporte_ventas_" + fecha + ".txt";

        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(nombreArchivo, true))) {
            writer.println("--- REPORTE DE VENTAS ---");
            while (!colaReportes.isEmpty()) {
                writer.println(colaReportes.poll().toString());
            }
            System.out.println("Reportes guardados en: " + nombreArchivo);
        } catch (java.io.IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}