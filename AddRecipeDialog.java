import javax.swing.*;
import java.awt.*;

public class AddRecipeDialog extends JDialog {
    private JTextField txtRecipeName, txtPrepTime, txtCookTime;
    private JComboBox<String> cmbCategory;
    private JTextArea txtIngredients, txtInstructions;
    private JButton btnSave, btnCancel;
    private User currentUser;
    private RecipeService recipeService;
    private MainFrame parentFrame;
    
    public AddRecipeDialog(MainFrame parent, User user, RecipeService service) {
        super(parent, "Add New Recipe", true);
        this.parentFrame = parent;
        this.currentUser = user;
        this.recipeService = service;
        initComponents();
    }
    
    private void initComponents() {
        setSize(600, 650);
        setLocationRelativeTo(getParent());
        setResizable(false);
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(Color.WHITE);
        
        // Title
        JLabel lblTitle = new JLabel("Create New Recipe");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Recipe Name
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Recipe Name:*"), gbc);
        
        gbc.gridx = 1;
        txtRecipeName = new JTextField(25);
        formPanel.add(txtRecipeName, gbc);
        
        // Category
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Category:*"), gbc);
        
        gbc.gridx = 1;
        String[] categories = {"Appetizer", "Main Course", "Dessert", "Beverage", "Salad", "Soup"};
        cmbCategory = new JComboBox<>(categories);
        formPanel.add(cmbCategory, gbc);
        
        // Prep Time
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Prep Time:*"), gbc);
        
        gbc.gridx = 1;
        txtPrepTime = new JTextField(25);
        formPanel.add(txtPrepTime, gbc);
        
        // Cook Time
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Cook Time:*"), gbc);
        
        gbc.gridx = 1;
        txtCookTime = new JTextField(25);
        formPanel.add(txtCookTime, gbc);
        
        // Ingredients
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        formPanel.add(new JLabel("Ingredients:*"), gbc);
        
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 0.4;
        txtIngredients = new JTextArea(6, 25);
        txtIngredients.setLineWrap(true);
        txtIngredients.setWrapStyleWord(true);
        txtIngredients.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JScrollPane scrollIngredients = new JScrollPane(txtIngredients);
        formPanel.add(scrollIngredients, gbc);
        
        // Instructions
        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(new JLabel("Instructions:*"), gbc);
        
        gbc.gridx = 1;
        gbc.weighty = 0.6;
        txtInstructions = new JTextArea(8, 25);
        txtInstructions.setLineWrap(true);
        txtInstructions.setWrapStyleWord(true);
        txtInstructions.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JScrollPane scrollInstructions = new JScrollPane(txtInstructions);
        formPanel.add(scrollInstructions, gbc);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        btnSave = new JButton("Save Recipe");
        btnSave.setFont(new Font("Arial", Font.BOLD, 13));
        btnSave.setBackground(new Color(76, 175, 80));
        btnSave.setForeground(Color.WHITE);
        btnSave.setPreferredSize(new Dimension(140, 35));
        btnSave.setFocusPainted(false);
        btnSave.addActionListener(e -> saveRecipe());
        
        btnCancel = new JButton("Cancel");
        btnCancel.setFont(new Font("Arial", Font.BOLD, 13));
        btnCancel.setBackground(new Color(158, 158, 158));
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setPreferredSize(new Dimension(140, 35));
        btnCancel.setFocusPainted(false);
        btnCancel.addActionListener(e -> dispose());
        
        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);
        
        mainPanel.add(lblTitle, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void saveRecipe() {
        String recipeName = txtRecipeName.getText().trim();
        String category = (String) cmbCategory.getSelectedItem();
        String prepTime = txtPrepTime.getText().trim();
        String cookTime = txtCookTime.getText().trim();
        String ingredients = txtIngredients.getText().trim();
        String instructions = txtInstructions.getText().trim();
        
        if (recipeName.isEmpty() || prepTime.isEmpty() || cookTime.isEmpty() || 
            ingredients.isEmpty() || instructions.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all required fields!", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Recipe recipe = new Recipe(recipeName, category, ingredients, instructions, 
                                   prepTime, cookTime, currentUser.getUsername());
        
        if (recipeService.addRecipe(recipe)) {
            JOptionPane.showMessageDialog(this, "Recipe added successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            parentFrame.refreshTable();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add recipe!", 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}