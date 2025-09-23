package com.example.recipesharing.service;

import com.example.recipesharing.model.Comment;
import com.example.recipesharing.model.Recipe;
import com.example.recipesharing.model.User;
import com.example.recipesharing.repository.CommentRepository;
import com.example.recipesharing.repository.RecipeRepository;
import com.example.recipesharing.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private RecipeRepository recipeRepository;

    @Autowired
    private UserRepository userRepository;

    public Comment addComment(Long recipeId, Long userId, String text) {
        Recipe recipe = recipeRepository.findById(recipeId).orElseThrow(() -> new RuntimeException("Recipe not found"));
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Comment c = new Comment();
        c.setRecipe(recipe);
        c.setUser(user);
        c.setText(text);
        return commentRepository.save(c);
    }
}
