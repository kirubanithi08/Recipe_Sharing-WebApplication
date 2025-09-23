package com.example.recipesharing.dto;

public class CommentDTO {
    private Long id;
    private String text;
    private Long recipeId;
    private Long userId;

    public CommentDTO() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public Long getRecipeId() { return recipeId; }
    public void setRecipeId(Long recipeId) { this.recipeId = recipeId; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}
