package com.example.recipesharing.service;

import com.example.recipesharing.model.Recipe;
import com.example.recipesharing.model.User;
import com.example.recipesharing.repository.RecipeRepository;
import com.example.recipesharing.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecipeService {

    @Autowired
    private RecipeRepository recipeRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Recipe> findAll() { return recipeRepository.findAll(); }

    public Optional<Recipe> findById(Long id) { return recipeRepository.findById(id); }

    public Recipe create(Recipe recipe, Long authorId) {
        if (authorId != null) {
            User u = userRepository.findById(authorId).orElse(null);
            recipe.setAuthor(u);
        }
        return recipeRepository.save(recipe);
    }

    public Recipe update(Long id, Recipe updates) {
        Recipe r = recipeRepository.findById(id).orElseThrow(() -> new RuntimeException("Recipe not found"));
        r.setTitle(updates.getTitle());
        r.setDescription(updates.getDescription());
        r.setCategory(updates.getCategory());
        return recipeRepository.save(r);
    }

    public void delete(Long id) { recipeRepository.deleteById(id); }
}
