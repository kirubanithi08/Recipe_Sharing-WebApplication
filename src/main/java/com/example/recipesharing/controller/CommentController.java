package com.example.recipesharing.controller;

import com.example.recipesharing.dto.CommentDTO;
import com.example.recipesharing.model.Comment;
import com.example.recipesharing.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping
    public ResponseEntity<?> addComment(@RequestBody CommentDTO dto) {
        Comment c = commentService.addComment(dto.getRecipeId(), dto.getUserId(), dto.getText());
        return ResponseEntity.ok(c);
    }
}
