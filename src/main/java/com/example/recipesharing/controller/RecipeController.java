package com.example.recipesharing.controller;

import com.example.recipesharing.model.Recipe;
import com.example.recipesharing.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {

    @Autowired
    private RecipeService recipeService;

    @GetMapping
    public List<Recipe> all() { return recipeService.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return recipeService.findById(id)
            .map(r -> ResponseEntity.ok(r))
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Recipe recipe, @RequestParam(required=false) Long authorId) {
        Recipe saved = recipeService.create(recipe, authorId);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Recipe recipe) {
        Recipe updated = recipeService.update(id, recipe);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        recipeService.delete(id);
        return ResponseEntity.ok().build();
    }
}
