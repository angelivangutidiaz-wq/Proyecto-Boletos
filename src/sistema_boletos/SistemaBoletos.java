/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistema_boletos;

/**
 *
 * @author gutie
 */
import java.util.HashMap;
import java.util.LinkedList;

public class SistemaBoletos {
    private HashMap<String, Double> mapaPrecios;
    private LinkedList<Boleto> listaVip;
    private LinkedList<Boleto> listaGeneral;
    private LinkedList<Boleto> listaPreferencial;

    public SistemaBoletos() {
        mapaPrecios = new HashMap<>();
        listaVip = new LinkedList<>();
        listaGeneral = new LinkedList<>();
        listaPreferencial = new LinkedList<>();
        
        //precios fijos definidos en el mapa
        mapaPrecios.put("VIP", 1500.0);
        mapaPrecios.put("General", 400.0);
        mapaPrecios.put("Preferencial", 800.0);
    }

    //actualizar precio de una categoría
    public void actualizarPrecio(String categoria, double nuevoPrecio) {
        if (mapaPrecios.containsKey(categoria)) {
            mapaPrecios.put(categoria, nuevoPrecio);
        }
    }

    //obtener precio para la interfaz
    public double consultarPrecio(String categoria) {
        return mapaPrecios.getOrDefault(categoria, 0.0);
    }
}
