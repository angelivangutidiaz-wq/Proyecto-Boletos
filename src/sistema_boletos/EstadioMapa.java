/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_boletos;

/**
 *
 * @author gutie
 */

public class EstadioMapa {
    // Matriz bidimensional para simular el mapa de asientos
    private boolean[][] asientos; 

    public EstadioMapa(int filas, int columnas) {
        // Inicializa la matriz: False es disponible, True es ocupado
        asientos = new boolean[filas][columnas];
    }

    // Validación: No se podrá comprar un asiento que ya esté ocupado
    public boolean verificarDisponibilidad(int fila, int columna) {
        if (fila >= 0 && fila < asientos.length && columna >= 0 && columna < asientos[0].length) {
            return !asientos[fila][columna]; 
        }
        return false;
    }

    // Al seleccionar un asiento, el sistema lo marca como ocupado (True)[cite: 1]
    public void ocuparAsiento(int fila, int columna) {
        asientos[fila][columna] = true;
    }
}
