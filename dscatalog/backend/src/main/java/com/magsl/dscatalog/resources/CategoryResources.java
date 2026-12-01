package com.magsl.dscatalog.resources;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.magsl.dscatalog.entities.Category;
import com.magsl.dscatalog.services.CategoryService;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping (value = "/categories")
public class CategoryResources {

    @Autowired 
    private CategoryService service;

    public CategoryResources(CategoryService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Category>> findAll() {
        List<Category> listCategories = service.findAll();
        return ResponseEntity.ok().body(listCategories);
    }

}
