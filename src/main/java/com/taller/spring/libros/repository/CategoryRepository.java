
package com.taller.spring.libros.repository;

import com.taller.spring.libros.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}