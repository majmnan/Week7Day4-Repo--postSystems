package com.example.datamanagementsystem.Service;

import com.example.datamanagementsystem.Model.Category;
import com.example.datamanagementsystem.Repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getAllCategories(){
        return categoryRepository.findAll();
    }

    public void addCategory(Category category){
        categoryRepository.save(category);
    }

    public Boolean updateCategory(Integer id, Category category){
        Category old = categoryRepository.findCategoryById(id);
        if(old == null)
            return false;

        old.setName(category.getName());
        categoryRepository.save(old);
        return true;
    }

    public Boolean deleteCategory(Integer id){
        Category category = categoryRepository.findCategoryById(id);
        if(category == null)
            return false;

        categoryRepository.delete(category);
        return true;
    }
}

