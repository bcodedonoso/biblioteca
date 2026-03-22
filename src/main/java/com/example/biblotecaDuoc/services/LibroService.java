package com.example.biblotecaDuoc.services;

import com.example.biblotecaDuoc.model.LibroModel;
import com.example.biblotecaDuoc.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service


public class LibroService {
    @Autowired
    private LibroRepository libroRepository;

    public List<LibroModel> getLibros(){
        return libroRepository.obtenerLibros();
    }

    public LibroModel saveLibro(LibroModel libro){
        return libroRepository.guardar(libro);
    }

    public LibroModel getLibroId(int id){
        return libroRepository.buscarPorId(id);
    }

    public LibroModel getLibroIsbn(String isbn){
        return libroRepository.buscarPorIsbn(isbn);
    }

    public List<LibroModel> getLibrosPorFecha(int fecha){
        return libroRepository.buscarPorFecha(fecha);
    }

    public List<LibroModel> getAutorEncontrar(String autor){
        return libroRepository.bucarPorAutor(autor);
    }

    public LibroModel getFechasAntigua(){
        return libroRepository.libroMasAntiguo();
    }

    public LibroModel getFechaReciente(){
        return  libroRepository.libroMasReciente();
    }

    public List<LibroModel> getLibrosOrdenadosManual() {
        return libroRepository.fechaCronologico();
    }
    public LibroModel updateLibro(LibroModel libro){
        return libroRepository.actualizar(libro);
    }

    public String deleteLibro(int id){
        libroRepository.eliminar(id);
        return "producto eliminado";
    }

    public int totalLibrosV2(){
        return libroRepository.totalLibros();
    }

}
