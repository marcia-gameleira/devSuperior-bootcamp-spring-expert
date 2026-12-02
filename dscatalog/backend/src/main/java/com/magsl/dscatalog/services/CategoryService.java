package com.magsl.dscatalog.services;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.magsl.dscatalog.dto.CategoryDTO;
import com.magsl.dscatalog.entities.Category;
import com.magsl.dscatalog.repositories.CategoryRepository;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }
    
    @Transactional (readOnly = true)
    public List<CategoryDTO> findAll() {
        List<Category> list = repository.findAll();
        List<CategoryDTO> listDto = list.stream()
                                    .map(x -> new CategoryDTO(x))
                                    .collect(Collectors.toList());
        return listDto;
        // List<CategoryDTO> listDto = new ArrayList<>(null);
        // for (Category cat : list) {
        //     listDto.add(new CategoryDTO(cat));
        // }
        // return listDto;
    }
}
