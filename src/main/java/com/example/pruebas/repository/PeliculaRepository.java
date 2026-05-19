package com.example.pruebas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.pruebas.dto.PeliculasActores;
import com.example.pruebas.model.Pelicula;

public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {
    @Query("SELECT p FROM Pelicula p WHERE p.anio >= 2000")
    List<Pelicula> getPeliculasModernas(); 
    
    @Query("SELECT p FROM pelicula WHERE p.titulo = :a")
    List<Pelicula> getPorTitulo(@Param("a") String a);

    List<Pelicula> findByTituloContaining(String a);
    // findByTituloStartingWith 
    // findByAnioGreaterThan
    // findByAnioBetween
    // findByDurationIsNotNull

    @Query("SELECT avg(p.duration) from Pelicula p")
    double getMediaDuracion();

    @Query("select p.titulo AS titulo, size(p.actores) AS numero from Pelicula p")
    List<PeliculasActores> getNumActores();
} 
