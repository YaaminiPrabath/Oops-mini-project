import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RecipeService {
    private FileManager fileManager;
    
    public RecipeService() {
        this.fileManager = new FileManager();
    }
    
    public boolean addRecipe(Recipe recipe) {
        return fileManager.saveRecipe(recipe);
    }
    
    public List<Recipe> getAllRecipes() {
        return fileManager.loadAllRecipes();
    }
    
    public List<Recipe> searchRecipes(String keyword) {
        List<Recipe> allRecipes = getAllRecipes();
        return allRecipes.stream()
            .filter(r -> r.getRecipeName().toLowerCase().contains(keyword.toLowerCase()) ||
                        r.getCategory().toLowerCase().contains(keyword.toLowerCase()) ||
                        r.getAuthor().toLowerCase().contains(keyword.toLowerCase()))
            .collect(Collectors.toList());
    }
    
    public List<Recipe> getRecipesByCategory(String category) {
        List<Recipe> allRecipes = getAllRecipes();
        return allRecipes.stream()
            .filter(r -> r.getCategory().equalsIgnoreCase(category))
            .collect(Collectors.toList());
    }
    
    public List<Recipe> getRecipesByAuthor(String author) {
        List<Recipe> allRecipes = getAllRecipes();
        return allRecipes.stream()
            .filter(r -> r.getAuthor().equalsIgnoreCase(author))
            .collect(Collectors.toList());
    }
    
    public boolean deleteRecipe(String recipeId) {
        return fileManager.deleteRecipe(recipeId);
    }
    
    public boolean updateRecipe(Recipe recipe) {
        return fileManager.saveRecipe(recipe);
    }
}