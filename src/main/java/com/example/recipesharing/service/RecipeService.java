package com.example.recipesharing.service;

import com.example.recipesharing.model.Recipe;
//import com.example.recipesharing.model.User;
import com.example.recipesharing.repository.RecipeRepository;
//import com.example.recipesharing.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecipeService {

    @Autowired
    private RecipeRepository recipeRepository;

//    @Autowired
//    private UserRepository userRepository;

//    public List<Recipe> findAll() {
//        return recipeRepository.findAll();
//    }


    public Page<Recipe> findAll(Pageable pageable) {
        return recipeRepository.findAll(pageable);
    }





    public Optional<Recipe> findById(Long id) {
        return recipeRepository.findById(id);
    }

    public Recipe create(Recipe recipe, Long authorId) {
//        if (authorId != null) {
//            User author = userRepository.findById(authorId)
//                    .orElseThrow(() -> new RuntimeException("Author not found"));
//            recipe.setAuthor(author);
//        }
        return recipeRepository.save(recipe);
    }

    public Optional<Recipe> update(Long id, Recipe updates) {
        return recipeRepository.findById(id)
                .map(existing -> {
                    existing.setTitle(updates.getTitle());
                    existing.setDescription(updates.getDescription());
                    existing.setCategory(updates.getCategory());
                    return recipeRepository.save(existing);
                });
    }

    public boolean delete(Long id) {
        return recipeRepository.findById(id)
                .map(r -> {
                    recipeRepository.delete(r);
                    return true;
                }).orElse(false);
    }


    public Page<Recipe> search(String title, String category, Pageable pageable) {
        if (title != null && category != null) {
            return recipeRepository.findByTitleContainingIgnoreCaseAndCategoryIgnoreCase(title, category, pageable);
        } else if (title != null) {
            return recipeRepository.findByTitleContainingIgnoreCase(title, pageable);
        } else if (category != null) {
            return recipeRepository.findByCategoryIgnoreCase(category, pageable);
        } else {
            return recipeRepository.findAll(pageable);
        }
    }




}
