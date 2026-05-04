/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_boletos;

/**
 *
 * @author gutie
 */
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReporteVenta {
    private String fechaHora;
    private String categoria;
    private int cantidadBoletos;
    private double ingresoTotal;
    private String detallesAsientos;

    public ReporteVenta(String categoria, int cantidad, double total, String asientos) {
        this.fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.categoria = categoria;
        this.cantidadBoletos = cantidad;
        this.ingresoTotal = total;
        this.detallesAsientos = asientos;
    }

    @Override
    public String toString() {
        return "Fecha: " + fechaHora + " | Cat: " + categoria + " | Cant: " + cantidadBoletos + 
               " | Total: $" + ingresoTotal + " | Asientos: " + detallesAsientos;
    }
}
