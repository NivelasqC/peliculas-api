package com.duoc.peliculas;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/peliculas")
public class PeliculaController {

    private List<Pelicula> peliculas = new ArrayList<>();

    public PeliculaController() {
        peliculas.add(new Pelicula(1, "Inception", 2010, "Christopher Nolan", "Ciencia ficcion", "Un ladron entra en los sueños"));
        peliculas.add(new Pelicula(2, "Titanic", 1997, "James Cameron", "Drama", "Amor en el Titanic"));
        peliculas.add(new Pelicula(3, "Matrix", 1999, "Wachowski", "Accion", "Realidad simulada"));
        peliculas.add(new Pelicula(4, "Interstellar", 2014, "Christopher Nolan", "Ciencia ficcion", "Viaje espacial"));
        peliculas.add(new Pelicula(5, "Gladiador", 2000, "Ridley Scott", "Accion", "Venganza romana"));
    }

    @GetMapping
    public List<Pelicula> obtenerPeliculas() {
        return peliculas;
    }

    @GetMapping("/{id}")
    public Pelicula obtenerPeliculaPorId(@PathVariable int id) {
        for (Pelicula p : peliculas) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
}