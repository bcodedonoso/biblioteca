package com.example.biblotecaDuoc.controller;


import com.example.biblotecaDuoc.model.LibroModel;
import com.example.biblotecaDuoc.services.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/libros")


public class LibroController {
    @Autowired
    private LibroService libroService;

    @GetMapping
    public List<LibroModel> listarLibros(){
        return libroService.getLibros();
    }

    @PostMapping
    public LibroModel agregarLibro(@RequestBody LibroModel libro){
        return libroService.saveLibro(libro);
    }

    @GetMapping("/{id}")
    public LibroModel bucarLibro(@PathVariable("id") int id){
        return libroService.getLibroId(id);
    }

    @GetMapping("/isbn/{isbn}")
    public LibroModel buscarIsbn(@PathVariable("isbn") String isbn){
        return libroService.getLibroIsbn(isbn);
    }

    @GetMapping("/fecha/{fecha}")
    public List<LibroModel> buscarPorFecha(@PathVariable("fecha") int fecha){
        return libroService.getLibrosPorFecha(fecha);
    }

    @GetMapping("/autor/{autor}")
    public List<LibroModel> buscarPorAutor(@PathVariable("autor") String autor){
        return libroService.getAutorEncontrar(autor);
    }

    @PutMapping("/{id}")
    public LibroModel actualizarLibro(@PathVariable int id, @RequestBody LibroModel libro){
        return libroService.updateLibro(libro);
    }

    @DeleteMapping("/{id}")
    public String eliminarLibro(@PathVariable int id){
        return libroService.deleteLibro(id);
    }
    @GetMapping("/total")
    public int totalLibrosV2(){
        return libroService.totalLibrosV2();
    }

    @GetMapping("/antiguo")
    public LibroModel fechaMasAntigua(){
        return libroService.getFechasAntigua();
    }

    @GetMapping("/actual")
    public LibroModel fechaMasReciente(){
        return libroService.getFechaReciente();
    }

    @GetMapping("/ordenados")
    public List<LibroModel> listarLibrosOrdenados() {
        return libroService.getLibrosOrdenadosManual();
    }

}
