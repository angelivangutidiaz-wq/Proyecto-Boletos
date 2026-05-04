/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_boletos;

/**
 *
 * @author gutie
 */

public class Boleto {
    private String idBoleto;
    private String categoria;
    private double precio;
    private String numeroAsiento; // Ejemplo: "A-5"
    private boolean estado; // true: Disponible, false: Vendido

    public Boleto(String idBoleto, String categoria, double precio, String numeroAsiento) {
        this.idBoleto = idBoleto;
        this.categoria = categoria;
        this.precio = precio;
        this.numeroAsiento = numeroAsiento;
        this.estado = true; // Inicialmente disponible
    }

    // --- CORRECCIÓN DEL MÉTODO SET ---
    public void setEstado(boolean estado) {
        this.estado = estado; // Ahora sí guarda el cambio de estado
    }

    // --- GETTERS NECESARIOS PARA REPORTES ---
    public String getIdBoleto() { return idBoleto; }
    public String getCategoria() { return categoria; }
    public double getPrecio() { return precio; }
    public String getNumeroAsiento() { return numeroAsiento; }
    public boolean isEstado() { return estado; }
}