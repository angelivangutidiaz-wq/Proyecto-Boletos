/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_boletos;

/**
 *
 * @author gutie
 */
public class MainPrueba {
    
    public static void main(String[] args) {
        GestorEstadio gestor = new GestorEstadio ();
    
        System.out.println("Iniciando Prueba");

        // Prueba de compra exitosa
        // Ejemplo de cómo llamar al nuevo método[cite: 1]
        gestor.comprarAsiento("VIP", 0, 0); 
        gestor.comprarAsiento("General", 5, 10);

        // Prueba de validación de duplicados
        System.out.println("Intentando comprar el mismo asiento...");
        gestor.comprarAsiento("VIP", 5, 2);

        // Llama al método que vacía la Cola y crea el archivo txt
        gestor.finalizarDiaYGuardarReportes(); 
    }
}
