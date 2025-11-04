import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private static final String RECIPE_DIR = "recipes";
    private static final String USER_DIR = "users";
    
    public FileManager() {
        createDirectories();
    }
    
    private void createDirectories() {
        new File(RECIPE_DIR).mkdirs();
        new File(USER_DIR).mkdirs();
    }
    
    // Recipe File Operations
    public boolean saveRecipe(Recipe recipe) {
        try {
            String filename = RECIPE_DIR + "/" + recipe.getRecipeId() + ".dat";
            FileOutputStream fos = new FileOutputStream(filename);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(recipe);
            oos.close();
            fos.close();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Recipe> loadAllRecipes() {
        List<Recipe> recipes = new ArrayList<>();
        File dir = new File(RECIPE_DIR);
        File[] files = dir.listFiles((d, name) -> name.endsWith(".dat"));
        
        if (files != null) {
            for (File file : files) {
                try {
                    FileInputStream fis = new FileInputStream(file);
                    ObjectInputStream ois = new ObjectInputStream(fis);
                    Recipe recipe = (Recipe) ois.readObject();
                    recipes.add(recipe);
                    ois.close();
                    fis.close();
                } catch (IOException | ClassNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }
        return recipes;
    }
    
    public boolean deleteRecipe(String recipeId) {
        File file = new File(RECIPE_DIR + "/" + recipeId + ".dat");
        return file.delete();
    }
    
    // User File Operations
    public boolean saveUser(User user) {
        try {
            String filename = USER_DIR + "/" + user.getUsername() + ".dat";
            FileOutputStream fos = new FileOutputStream(filename);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(user);
            oos.close();
            fos.close();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public User loadUser(String username) {
        try {
            String filename = USER_DIR + "/" + username + ".dat";
            File file = new File(filename);
            if (!file.exists()) return null;
            
            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);
            User user = (User) ois.readObject();
            ois.close();
            fis.close();
            return user;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<User> loadAllUsers() {
        List<User> users = new ArrayList<>();
        File dir = new File(USER_DIR);
        File[] files = dir.listFiles((d, name) -> name.endsWith(".dat"));
        
        if (files != null) {
            for (File file : files) {
                try {
                    FileInputStream fis = new FileInputStream(file);
                    ObjectInputStream ois = new ObjectInputStream(fis);
                    User user = (User) ois.readObject();
                    users.add(user);
                    ois.close();
                    fis.close();
                } catch (IOException | ClassNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }
        return users;
    }
}