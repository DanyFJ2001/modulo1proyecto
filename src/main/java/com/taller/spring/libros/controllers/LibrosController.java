package com.taller.spring.libros.controllers;

import com.taller.spring.libros.models.Libros;
import com.taller.spring.libros.services.CategoryService;
import com.taller.spring.libros.services.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.stream.Collectors;

@Controller
public class LibrosController {

    @Autowired
    CategoryService categoryService;

    @Autowired
    LibroService libroService;

    @GetMapping("/")
    public String home(Model model, Authentication authentication){
        //Obtener el rol del usuario autenticado
        String role = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));
        model.addAttribute("role", role);
        model.addAttribute("libros", libroService.getAllLibros());
        return "libro/home";
    }

    @GetMapping("/add-libro")
    public String getFormLibro(Model model){
        //Enviar a la vista la lista de categorías
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("libro", new Libros());
        return "libro/add-libro";
    }

    @PostMapping("/add-libro")
    public String addLibro(@ModelAttribute Libros libro){
        libroService.saveLibro(libro);
        return "redirect:/";
    }

    @GetMapping("/libro/edit/{id}")
    public String getFormLibroEdit(@PathVariable Long id, Model model){
        //Capturando el libro con el id que coincide
        Libros libro = libroService.getLibroById(id).orElseThrow();
        model.addAttribute("libro", libro);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "libro/add-libro";
    }

    @PostMapping("/libro/edit/{id}")
    public String updateLibro(@PathVariable Long id, @ModelAttribute Libros libro){
        libro.setId(id); //Modificar por el id de la url (TEMAS DE SEGURIDAD)
        libroService.saveLibro(libro);
        return "redirect:/";
    }

    @PostMapping("/libro/delete/{id}")
    public String deleteLibro(@PathVariable Long id){
        libroService.deleteLibro(id);
        return "redirect:/";
    }

}