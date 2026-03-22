package com.example.biblotecaDuoc.repository;

import com.example.biblotecaDuoc.model.LibroModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class LibroRepository {



    private List<LibroModel> listaLibros = new ArrayList<>();

    public LibroRepository(){
        listaLibros.add(new LibroModel(1, "9789569646638", "Fuego y Sangre", "Penguin Random House Grupo Editorial", 2018, "George R. R. Martin"));
        listaLibros.add(new LibroModel(2, "9789563494150", "Quique Hache: El Mall Embrujado y Otras Historias", "Sm Ediciones", 2014, "Sergio Gomez"));
        listaLibros.add(new LibroModel(3, "9781484256251", "Spring Boot Persistence Best Practices", "Apress", 2020, "Anghel Leonard"));
        listaLibros.add(new LibroModel(4, "9789566075752", "Harry Potter y la piedra filosofal", "Salamandra", 2024, "J. K. Rowling"));
        listaLibros.add(new LibroModel(5, "9780439139601", "Harry Potter y el prisionero de Azkaban", "Scholastic", 1999, "J. K. Rowling"));
        listaLibros.add(new LibroModel(6, "9780439136365", "Harry Potter y el cáliz de fuego", "Scholastic", 2000, "J. K. Rowling"));
        listaLibros.add(new LibroModel(7, "9780321127426", "Effective Java", "Addison-Wesley", 2008, "Joshua Bloch"));
        listaLibros.add(new LibroModel(8, "9780134685991", "Clean Architecture", "PrenticeHall", 2017, "Robert C. Martin"));
        listaLibros.add(new LibroModel(9, "9780201633610", "Design Patterns", "Addison-Wesley", 1994, "Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides"));
        listaLibros.add(new LibroModel(10, "9780132350884", "Clean Code", "Prentice Hall", 2008, "Robert C. Martin"));
    }


    public List<LibroModel> obtenerLibros() {
        return listaLibros;
    }

    public LibroModel buscarPorId(int id){

       for(LibroModel libro : listaLibros){

           if (libro.getId() == id){
               return libro;
           }
       }
       return null;
    }

    public LibroModel buscarPorIsbn(String isbn){
        for(LibroModel libro : listaLibros){
            if(libro.getIsbn().equals(isbn)){
                return libro;
            }
        }
        return null;
    }

    public List<LibroModel> buscarPorFecha(int fecha){

        List<LibroModel> librosEncontrados = new ArrayList<>();

        for(LibroModel libro : listaLibros){
            if(libro.getFechaPublicacion() == fecha){
                librosEncontrados.add(libro);
            }
        }
        return librosEncontrados;
    }

    public List<LibroModel> bucarPorAutor(String autor){

        List<LibroModel> autoresEncontrados = new ArrayList<>();

        for(LibroModel libro : listaLibros){
            if(libro.getAutor().equals(autor)){
                autoresEncontrados.add(libro);
            }
        }
        return autoresEncontrados;
    }

    public LibroModel libroMasAntiguo(){

        if (listaLibros.isEmpty()){
            return null;
        }
        LibroModel libroAntiguo = listaLibros.get(0);

        for(LibroModel libro : listaLibros){
            if(libro.getFechaPublicacion() < libroAntiguo.getFechaPublicacion()){
                libroAntiguo = libro;
            }
        }
        return libroAntiguo;

    }

    public LibroModel libroMasReciente(){

        if(listaLibros.isEmpty()){
            return null;
        }
        LibroModel libroReciente = listaLibros.get(0);
        for(LibroModel libro : listaLibros){
            if(libro.getFechaPublicacion() > libroReciente.getFechaPublicacion()){
                libroReciente = libro;
            }
        }
        return libroReciente;
    }

    public List<LibroModel> fechaCronologico(){
        List<LibroModel> listaOrdenada = new ArrayList<>();

        int n = listaOrdenada.size();

        for(int i = 0; i < n - 1; i++){
            for(int j =0; j < n - i - 1; j++){
                LibroModel libroActual = listaOrdenada.get(j);
                LibroModel libroSiguiente = listaOrdenada.get(j +1);

                if (libroActual.getFechaPublicacion() > libroSiguiente.getFechaPublicacion()){
                    LibroModel temporal = listaOrdenada.get(j);
                    listaOrdenada.set(j, listaOrdenada.get(j+1));
                    listaOrdenada.set(j + 1, temporal);
                }
            }

        }
        return listaOrdenada;
    }

    public LibroModel guardar(LibroModel lib){
        listaLibros.add(lib);
        return lib;

    }

    public LibroModel actualizar(LibroModel lib){
        int id = 0;
        int idPosicion =0;

        for (int i =0; i < listaLibros.size(); i++){
            if (listaLibros.get(i).getId() == lib.getId()){
                id = lib.getId();
                idPosicion = i;
            }
        }

        LibroModel libro1 = new LibroModel();
        libro1.setId(id);
        libro1.setTitulo(lib.getTitulo());
        libro1.setAutor(lib.getAutor());
        libro1.setFechaPublicacion(lib.getFechaPublicacion());
        libro1.setEditorial(lib.getEditorial());
        libro1.setIsbn(lib.getIsbn());

        listaLibros.set(idPosicion, libro1);
        return libro1;
    }

    public void eliminar(int id){
        LibroModel libro = buscarPorId(id);
        if (libro != null){
            listaLibros.remove(libro);
        }

//        int idPosicion = 0;
//        for(int i = 0; i< listaLibros.size(); i++){
//            if ( listaLibros.get(i).getId() == id){
//                idPosicion = i;
//                break;
//
//            }
//        }

//        if (idPosicion > 0){
//            listaLibros.remove(idPosicion);
//        }

        listaLibros.removeIf(x -> x.getId() == id);
    }

    public int totalLibros(){
        return listaLibros.size();
    }




}
