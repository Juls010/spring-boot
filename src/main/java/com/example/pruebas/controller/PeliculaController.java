package com.example.pruebas.controller;
import com.example.pruebas.repository.PeliculaRepository;
import java.util.List;
import com.example.pruebas.service.PeliculaService;

import jakarta.validation.Valid;

import org.apache.catalina.connector.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.pruebas.dto.PeliculasActores;
import com.example.pruebas.model.Pelicula;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    private final PeliculaRepository peliculaRepository;
    private final PeliculaService peliculaService;
   
    PeliculaController(PeliculaService peliculaService, PeliculaRepository peliculaRepository) {
        this.peliculaService = peliculaService;
        this.peliculaRepository = peliculaRepository;
    }

    @GetMapping
    public List<Pelicula> obtenerTodas() {
            return peliculaService.obtenerTodas();
    }

    @PostMapping
    public ResponseEntity<Pelicula> crearPelicula(@Valid @RequestBody Pelicula p) {
        return new ResponseEntity<>(peliculaService.crearPeli(p), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pelicula> obtenerPeliculaPorId(@PathVariable Long id) {
        return ResponseEntity.ok(peliculaService.buscarId(id));       
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pelicula> actualizar(@PathVariable Long id,@Valid @RequestBody Pelicula p){
        return ResponseEntity.ok(peliculaService.actualizar(p, id));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity <Void> borrarPeli(@PathVariable Long id){
        peliculaService.borrar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{peliculaId}/actores/{actor_id}")
    public ResponseEntity<Pelicula> asignarActor(@PathVariable Long peliculaId, @PathVariable Long actorId) {
        return ResponseEntity.ok(peliculaService.asignarActor(peliculaId, actorId));
    }

    @PutMapping("/{peliculaId}/actores/{actor_id}")
    public ResponseEntity<Pelicula> desasignarActor(@PathVariable Long peliculaId, @PathVariable Long actorId) {
        return ResponseEntity.ok(peliculaService.desasignarActor(peliculaId, actorId));
    }

    @GetMapping("/hola")
    public List<Pelicula> getModernas() {
        return peliculaService.getModernas();
    }
    
    @GetMapping("/adios")
    public List<Pelicula> getPalabraExacta(@RequestParam String param) {
        return peliculaService.getPalabraExacta(param);
    }
    
    @GetMapping("/chao")
    public List<Pelicula> getPalabraContiene(@RequestParam String param) {
        return peliculaService.getcontiene(param);
    }
    
    @GetMapping("/media")
    public double getMediaDuration() {
        return peliculaService.getMediaDuration();
    }
    
    @GetMapping("/numActores")
    public List<PeliculasActores> getNumActores() {
        return peliculaService.getActores();
    }
}
