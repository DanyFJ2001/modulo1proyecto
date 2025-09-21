package com.taller.spring.libros.services;

import com.taller.spring.libros.models.Libros;
import com.taller.spring.libros.repository.LibroRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    @Autowired
    LibroRespository libroRepository;

    //Guardar el libro
    public Libros saveLibro(Libros libro){
        return libroRepository.save(libro);
    }

    //Listar libros
    public List<Libros> getAllLibros(){
        return libroRepository.findAll();
    }

    //Actualizar libro
    public Optional<Libros> getLibroById(Long id){
        return libroRepository.findById(id);
    }

    //Eliminar libro
    public void deleteLibro(Long id){
        libroRepository.deleteById(id);
    }
}