package com.taller.spring.libros.repository;


import com.taller.spring.libros.models.Libros;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRespository extends JpaRepository<Libros, Long> {
}
