package com.amancay.controladores;

import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController // rutas URL de tipo API
public class ControladorPeliculas {

    private static HashMap<String, String> listaPeliculas = new HashMap<String, String>();

    // Constructor
    public ControladorPeliculas() {
        listaPeliculas.put("Winnie the Pooh", "Don Hall");    
        listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
        listaPeliculas.put("Tarzán", "Kevin Lima");        
        listaPeliculas.put("Mulán", "Barry Cook");
        listaPeliculas.put("Oliver", "Kevin Lima");    
        listaPeliculas.put("Big Hero 6", "Don Hall");    
    }

    // Ruta: /peliculas
    @GetMapping("/peliculas")
    public String obtenerTodasLasPeliculas() {
        if (listaPeliculas.isEmpty()) {
            return "No hay películas disponibles en el catálogo.";
        }
        
        StringBuilder listado = new StringBuilder("<h3>Catálogo de Películas Disponibles:</h3><ul>");
        for (String pelicula : listaPeliculas.keySet()) {
            listado.append("<li>").append(pelicula).append("</li>");
        }
        listado.append("</ul>");
        
        return listado.toString();
    }

    // Ruta: /peliculas/{nombre}
    @GetMapping("/peliculas/{nombre}")
    public String obtenerPeliculaPorNombre(@PathVariable("nombre") String nombrePelicula) {
        String director = listaPeliculas.get(nombrePelicula);

        if (director != null) {
            return "Película: <strong>" + nombrePelicula + "</strong> | Director: " + director;
        } else {
            return "La película no se encuentra en nuestra lista.";
        }
    }

    // Ruta: /peliculas/director/{nombre}
    @GetMapping("/peliculas/director/{nombre}")
    public String obtenerPeliculasPorDirector(@PathVariable("nombre") String nombreDirector) {
        StringBuilder peliculasDelDirector = new StringBuilder();
        boolean encontrado = false;

        for (Map.Entry<String, String> elemento : listaPeliculas.entrySet()) {
            if (elemento.getValue().equalsIgnoreCase(nombreDirector)) {
                if (!encontrado) {
                    peliculasDelDirector.append("<h3>Películas dirigidas por ").append(elemento.getValue()).append(":</h3><ul>");
                    encontrado = true;
                }
                peliculasDelDirector.append("<li>").append(elemento.getKey()).append("</li>");
            }
        }

        if (encontrado) {
            peliculasDelDirector.append("</ul>");
            return peliculasDelDirector.toString();
        } else {
            return "No contamos con películas con ese director en nuestra lista.";
        }
    }
}