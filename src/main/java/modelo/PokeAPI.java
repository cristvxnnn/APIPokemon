/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package modelo;

import java.util.List;
import java.util.Map;

/**
 *
 * @author crstc
 */
public class PokeAPI {

    private String nombre;
    private int id;
    private int altura;
    private int peso;
    private String imagenUrl;
    private List<String> tipos;
    private Map<String, Integer> stats;

    public PokeAPI(String nombre, int id, int altura, int peso, String imagenUrl, List<String> tipos, Map<String, Integer> stats) {
        this.nombre = nombre;
        this.id = id;
        this.altura = altura;
        this.peso = peso;
        this.imagenUrl = imagenUrl;
        this.tipos = tipos;
        this.stats = stats;
    }

    public String getNombre() {
        return nombre;
    }

    public int getId() {
        return id;
    }

    public int getAltura() {
        return altura;
    }

    public int getPeso() {
        return peso;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public List<String> getTipos() {
        return tipos;
    }

    public Map<String, Integer> getStats() {
        return stats;
    }
    
}
