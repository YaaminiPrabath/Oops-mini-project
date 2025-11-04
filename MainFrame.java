import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {
    private User currentUser;
    private RecipeService recipeService;
    private JTable recipeTable;
    private DefaultTableModel tableModel;
    private JTextField txtSearch;
    private JComboBox<String> cmbCategory;
    
    public MainFrame(User user) {
        this.currentUser = user;
        this.recipeService = new RecipeService();
        initComponents();
        loadRecipes();
    }
    
    private void initComponents() {
        setTitle("Recipe Portal - Welcome " + currentUser.getFullName());
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(new Color(245, 245, 245));
        
        // Top Panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(76, 175, 80));
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel lblWelcome = new JLabel("Recipe Sharing Portal");
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 24));
        lblWelcome.setForeground(Color.WHITE);
        
        JButton btnLogout = new JButton("Logout");
        btnLogout.setFont(new Font("Arial", Font.BOLD, 12));
        btnLogout.setBackground(new Color(244, 67, 54));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFocusPainted(false);
        btnLogout.addActionListener(e -> logout());
        
        topPanel.add(lblWelcome, BorderLayout.WEST);
        topPanel.add(btnLogout, BorderLayout.EAST);
        
        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchPanel.setBackground(Color.WHITE);
        
        searchPanel.add(new JLabel("Search:"));
        txtSearch = new JTextField(20);
        searchPanel.add(txtSearch);
        
        JButton btnSearch = new JButton("Search");
        btnSearch.setBackground(new Color(33, 150, 243));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFocusPainted(false);
        btnSearch.addActionListener(e -> searchRecipes());
        searchPanel.add(btnSearch);
        
        searchPanel.add(new JLabel("  Category:"));
        String[] categories = {"All", "Appetizer", "Main Course", "Dessert", "Beverage", "Salad", "Soup"};
        cmbCategory = new JComboBox<>(categories);
        cmbCategory.addActionListener(e -> filterByCategory());
        searchPanel.add(cmbCategory);
        
        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.setBackground(new Color(156, 39, 176));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFocusPainted(false);
        btnRefresh.addActionListener(e -> loadRecipes());
        searchPanel.add(btnRefresh);
        
        // Table Panel
        String[] columns = {"Recipe Name", "Category", "Prep Time", "Cook Time", "Author", "Rating"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        recipeTable = new JTable(tableModel);
        recipeTable.setRowHeight(25);
        recipeTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        recipeTable.setFont(new Font("Arial", Font.PLAIN, 12));
        recipeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(recipeTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton btnAdd = new JButton("Add Recipe");
        btnAdd.setFont(new Font("Arial", Font.BOLD, 13));
        btnAdd.setBackground(new Color(76, 175, 80));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setPreferredSize(new Dimension(140, 40));
        btnAdd.setFocusPainted(false);
        btnAdd.addActionListener(e -> openAddRecipeDialog());
        
        JButton btnView = new JButton("View Details");
        btnView.setFont(new Font("Arial", Font.BOLD, 13));
        btnView.setBackground(new Color(33, 150, 243));
        btnView.setForeground(Color.WHITE);
        btnView.setPreferredSize(new Dimension(140, 40));
        btnView.setFocusPainted(false);
        btnView.addActionListener(e -> viewRecipeDetails());
        
        JButton btnDelete = new JButton("Delete Recipe");
        btnDelete.setFont(new Font("Arial", Font.BOLD, 13));
        btnDelete.setBackground(new Color(244, 67, 54));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setPreferredSize(new Dimension(140, 40));
        btnDelete.setFocusPainted(false);
        btnDelete.addActionListener(e -> deleteRecipe());
        
        JButton btnMyRecipes = new JButton("My Recipes");
        btnMyRecipes.setFont(new Font("Arial", Font.BOLD, 13));
        btnMyRecipes.setBackground(new Color(255, 152, 0));
        btnMyRecipes.setForeground(Color.WHITE);
        btnMyRecipes.setPreferredSize(new Dimension(140, 40));
        btnMyRecipes.setFocusPainted(false);
        btnMyRecipes.addActionListener(e -> showMyRecipes());
        
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnView);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnMyRecipes);
        
        // Add components to main panel
        mainPanel.add(topPanel, BorderLayout.NORTH);
        
        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.add(searchPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    private void loadRecipes() {
        tableModel.setRowCount(0);
        List<Recipe> recipes = recipeService.getAllRecipes();
        for (Recipe recipe : recipes) {
            Object[] row = {
                recipe.getRecipeName(),
                recipe.getCategory(),
                recipe.getPrepTime(),
                recipe.getCookTime(),
                recipe.getAuthor(),
                recipe.getRating() + "/5"
            };
            tableModel.addRow(row);
        }
    }
    
    private void searchRecipes() {
        String keyword = txtSearch.getText().trim();
        if (keyword.isEmpty()) {
            loadRecipes();
            return;
        }
        
        tableModel.setRowCount(0);
        List<Recipe> recipes = recipeService.searchRecipes(keyword);
        for (Recipe recipe : recipes) {
            Object[] row = {
                recipe.getRecipeName(),
                recipe.getCategory(),
                recipe.getPrepTime(),
                recipe.getCookTime(),
                recipe.getAuthor(),
                recipe.getRating() + "/5"
            };
            tableModel.addRow(row);
        }
    }
    
    private void filterByCategory() {
        String category = (String) cmbCategory.getSelectedItem();
        if (category.equals("All")) {
            loadRecipes();
            return;
        }
        
        tableModel.setRowCount(0);
        List<Recipe> recipes = recipeService.getRecipesByCategory(category);
        for (Recipe recipe : recipes) {
            Object[] row = {
                recipe.getRecipeName(),
                recipe.getCategory(),
                recipe.getPrepTime(),
                recipe.getCookTime(),
                recipe.getAuthor(),
                recipe.getRating() + "/5"
            };
            tableModel.addRow(row);
        }
    }
    
    private void showMyRecipes() {
        tableModel.setRowCount(0);
        List<Recipe> recipes = recipeService.getRecipesByAuthor(currentUser.getUsername());
        for (Recipe recipe : recipes) {
            Object[] row = {
                recipe.getRecipeName(),
                recipe.getCategory(),
                recipe.getPrepTime(),
                recipe.getCookTime(),
                recipe.getAuthor(),
                recipe.getRating() + "/5"
            };
            tableModel.addRow(row);
        }
    }
    
    private void openAddRecipeDialog() {
        new AddRecipeDialog(this, currentUser, recipeService).setVisible(true);
    }
    
    private void viewRecipeDetails() {
        int selectedRow = recipeTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a recipe to view!", 
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String recipeName = (String) tableModel.getValueAt(selectedRow, 0);
        List<Recipe> recipes = recipeService.getAllRecipes();
        Recipe selectedRecipe = recipes.stream()
            .filter(r -> r.getRecipeName().equals(recipeName))
            .findFirst()
            .orElse(null);
        
        if (selectedRecipe != null) {
            new RecipeDetailsDialog(this, selectedRecipe, recipeService).setVisible(true);
        }
    }
    
    private void deleteRecipe() {
        int selectedRow = recipeTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a recipe to delete!", 
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String recipeName = (String) tableModel.getValueAt(selectedRow, 0);
        String author = (String) tableModel.getValueAt(selectedRow, 4);
        
        if (!author.equals(currentUser.getUsername())) {
            JOptionPane.showMessageDialog(this, "You can only delete your own recipes!", 
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this recipe?", 
            "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            List<Recipe> recipes = recipeService.getAllRecipes();
            Recipe recipeToDelete = recipes.stream()
                .filter(r -> r.getRecipeName().equals(recipeName))
                .findFirst()
                .orElse(null);
            
            if (recipeToDelete != null && recipeService.deleteRecipe(recipeToDelete.getRecipeId())) {
                JOptionPane.showMessageDialog(this, "Recipe deleted successfully!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                loadRecipes();
            }
        }
    }
    
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to logout?", 
            "Confirm Logout", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            new LoginFrame().setVisible(true);
            this.dispose();
        }
    }
    
    public void refreshTable() {
        loadRecipes();
    }
}