package com.magsl.dscatalog.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import com.magsl.dscatalog.dto.CategoryDTO;
import com.magsl.dscatalog.entities.Category;
import com.magsl.dscatalog.repositories.CategoryRepository;
import com.magsl.dscatalog.services.exceptions.EntityNotFoundException;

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

    @Transactional (readOnly = true)
    public CategoryDTO findById(Long id) {
        Category entity = repository.findById(id)
                          .orElseThrow(() -> new EntityNotFoundException("Entity not found."));
        return new CategoryDTO(entity);
    }

    @Transactional
    public CategoryDTO insert(CategoryDTO dto) {
        Category entity = new Category();
        entity.setName(dto.getName());
        entity = repository.save(entity);
        return new CategoryDTO(entity);
    }

}
