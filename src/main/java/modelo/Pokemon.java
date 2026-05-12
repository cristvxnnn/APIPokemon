/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package modelo;


import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/**
 *
 *  @author crstc 
 */
public class Pokemon {

    private int id;
    private String nombre;
    private int altura;
    private int peso;
    private String imagenUrl;
    private List<String> tipos;
    private Map<String, Integer> stats;

    public Pokemon(JSONObject json) {
        this.nombre = json.getString("name");
        this.id = json.getInt("id");
        this.altura = json.getInt("height");
        this.peso = json.getInt("weight");
        this.imagenUrl = json
                .getJSONObject("sprites")
                .getJSONObject("other")
                .getJSONObject("official-artwork")
                .getString("front_default");
        this.tipos = new ArrayList<>();
        JSONArray tiposArr = json.getJSONArray ("types");
        for (int i=0; i<tiposArr.length(); i++){
            String tipo = tiposArr.getJSONObject(i).getJSONObject("type").getString("name");
            this.tipos.add(tipo);
        }
        
        this.stats = new LinkedHashMap<>();
        JSONArray statsArr = json.getJSONArray("stats");
        for (int i = 0; i < statsArr.length(); i++) {
            JSONObject s = statsArr.getJSONObject(i);
            String statNombre = s.getJSONObject("stat").getString("name");
            int baseStat      = s.getInt("base_stat");
            this.stats.put(statNombre, baseStat);
        }
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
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

    @Override
    public String toString() {
        return "Pokemon{id=" + id + ", nombre=" + nombre + ", tipos=" + tipos + "}";
    }
}
