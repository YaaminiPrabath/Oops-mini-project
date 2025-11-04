import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Recipe implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String recipeId;
    private String recipeName;
    private String category;
    private String ingredients;
    private String instructions;
    private String prepTime;
    private String cookTime;
    private String author;
    private int rating;
    
    public Recipe() {
        this.recipeId = generateId();
        this.rating = 0;
    }
    
    public Recipe(String recipeName, String category, String ingredients, 
                  String instructions, String prepTime, String cookTime, String author) {
        this.recipeId = generateId();
        this.recipeName = recipeName;
        this.category = category;
        this.ingredients = ingredients;
        this.instructions = instructions;
        this.prepTime = prepTime;
        this.cookTime = cookTime;
        this.author = author;
        this.rating = 0;
    }
    
    private String generateId() {
        return "RCP" + System.currentTimeMillis();
    }
    
    // Getters and Setters
    public String getRecipeId() { return recipeId; }
    public void setRecipeId(String recipeId) { this.recipeId = recipeId; }
    
    public String getRecipeName() { return recipeName; }
    public void setRecipeName(String recipeName) { this.recipeName = recipeName; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public String getIngredients() { return ingredients; }
    public void setIngredients(String ingredients) { this.ingredients = ingredients; }
    
    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }
    
    public String getPrepTime() { return prepTime; }
    public void setPrepTime(String prepTime) { this.prepTime = prepTime; }
    
    public String getCookTime() { return cookTime; }
    public void setCookTime(String cookTime) { this.cookTime = cookTime; }
    
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
    
    @Override
    public String toString() {
        return recipeName + " (" + category + ") - by " + author;
    }
}