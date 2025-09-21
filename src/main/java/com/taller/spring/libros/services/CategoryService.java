package com.taller.spring.libros.services;

import com.taller.spring.libros.models.Category;
import com.taller.spring.libros.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    CategoryRepository categoryRepository;

    public List<Category> getAllCategories(){
        return categoryRepository.findAll();  //lista de categorías
    }
}