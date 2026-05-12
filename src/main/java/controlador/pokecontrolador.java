/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.Pokemon;
import org.json.JSONObject;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class pokecontrolador {

    private static final HttpClient httpClient = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_2)
            .build();

    private static final String API_URL = "https://pokeapi.co/api/v2/pokemon/";

    public Pokemon getPokemon(String nombre) throws IOException, InterruptedException {

        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(API_URL + nombre.toLowerCase().trim()))
                .header("Accept", "application/json")
                .build();

        HttpResponse<String> response = httpClient.send(request,
                HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            System.out.println("error: " + response.statusCode());
            return null;
        }


        String jsonString = response.body();
        JSONObject jsonObject = new JSONObject(jsonString);
        Pokemon pokemon = new Pokemon(jsonObject);

        return pokemon;
    }
}
