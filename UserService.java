import java.util.List;

public class UserService {
    private FileManager fileManager;
    
    public UserService() {
        this.fileManager = new FileManager();
    }
    
    public boolean registerUser(User user) {
        // Check if username already exists
        if (fileManager.loadUser(user.getUsername()) != null) {
            return false;
        }
        return fileManager.saveUser(user);
    }
    
    public User login(String username, String password) {
        User user = fileManager.loadUser(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
    
    public List<User> getAllUsers() {
        return fileManager.loadAllUsers();
    }
    
    public boolean updateUser(User user) {
        return fileManager.saveUser(user);
    }
}