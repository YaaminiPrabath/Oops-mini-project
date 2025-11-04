import javax.swing.*;
import java.awt.*;

public class RecipeDetailsDialog extends JDialog {
    private Recipe recipe;
    private RecipeService recipeService;
    private JLabel lblRating;
    private JComboBox<Integer> cmbRating;
    
    public RecipeDetailsDialog(JFrame parent, Recipe recipe, RecipeService service) {
        super(parent, "Recipe Details", true);
        this.recipe = recipe;
        this.recipeService = service;
        initComponents();
    }
    
    private void initComponents() {
        setSize(650, 700);
        setLocationRelativeTo(getParent());
        setResizable(false);
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(Color.WHITE);
        
        // Title Panel
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(new Color(76, 175, 80));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel lblTitle = new JLabel(recipe.getRecipeName());
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(Color.WHITE);
        titlePanel.add(lblTitle, BorderLayout.CENTER);
        
        // Details Panel
        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new BoxLayout(detailsPanel, BoxLayout.Y_AXIS));
        detailsPanel.setBackground(Color.WHITE);
        detailsPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Info Section
        JPanel infoPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        infoPanel.setBackground(Color.WHITE);
        
        addInfoRow(infoPanel, "Category:", recipe.getCategory());
        addInfoRow(infoPanel, "Prep Time:", recipe.getPrepTime());
        addInfoRow(infoPanel, "Cook Time:", recipe.getCookTime());
        addInfoRow(infoPanel, "Author:", recipe.getAuthor());
        
        JLabel lblRatingLabel = new JLabel("Rating:");
        lblRatingLabel.setFont(new Font("Arial", Font.BOLD, 14));
        infoPanel.add(lblRatingLabel);
        
        lblRating = new JLabel(recipe.getRating() + "/5 ⭐");
        lblRating.setFont(new Font("Arial", Font.PLAIN, 14));
        infoPanel.add(lblRating);
        
        detailsPanel.add(infoPanel);
        detailsPanel.add(Box.createVerticalStrut(20));
        
        // Ingredients Section
        JLabel lblIngredientsTitle = new JLabel("Ingredients:");
        lblIngredientsTitle.setFont(new Font("Arial", Font.BOLD, 16));
        detailsPanel.add(lblIngredientsTitle);
        detailsPanel.add(Box.createVerticalStrut(5));
        
        JTextArea txtIngredients = new JTextArea(recipe.getIngredients());
        txtIngredients.setFont(new Font("Arial", Font.PLAIN, 13));
        txtIngredients.setEditable(false);
        txtIngredients.setLineWrap(true);
        txtIngredients.setWrapStyleWord(true);
        txtIngredients.setBackground(new Color(245, 245, 245));
        txtIngredients.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JScrollPane scrollIngredients = new JScrollPane(txtIngredients);
        scrollIngredients.setPreferredSize(new Dimension(600, 120));
        detailsPanel.add(scrollIngredients);
        detailsPanel.add(Box.createVerticalStrut(15));
        
        // Instructions Section
        JLabel lblInstructionsTitle = new JLabel("Instructions:");
        lblInstructionsTitle.setFont(new Font("Arial", Font.BOLD, 16));
        detailsPanel.add(lblInstructionsTitle);
        detailsPanel.add(Box.createVerticalStrut(5));
        
        JTextArea txtInstructions = new JTextArea(recipe.getInstructions());
        txtInstructions.setFont(new Font("Arial", Font.PLAIN, 13));
        txtInstructions.setEditable(false);
        txtInstructions.setLineWrap(true);
        txtInstructions.setWrapStyleWord(true);
        txtInstructions.setBackground(new Color(245, 245, 245));
        txtInstructions.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JScrollPane scrollInstructions = new JScrollPane(txtInstructions);
        scrollInstructions.setPreferredSize(new Dimension(600, 150));
        detailsPanel.add(scrollInstructions);
        
        // Rating Panel
        JPanel ratingPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 15));
        ratingPanel.setBackground(Color.WHITE);
        
        JLabel lblRateThis = new JLabel("Rate this recipe:");
        lblRateThis.setFont(new Font("Arial", Font.BOLD, 14));
        ratingPanel.add(lblRateThis);
        
        Integer[] ratings = {1, 2, 3, 4, 5};
        cmbRating = new JComboBox<>(ratings);
        cmbRating.setSelectedItem(recipe.getRating() == 0 ? 5 : recipe.getRating());
        ratingPanel.add(cmbRating);
        
        JButton btnRate = new JButton("Submit Rating");
        btnRate.setFont(new Font("Arial", Font.BOLD, 12));
        btnRate.setBackground(new Color(255, 152, 0));
        btnRate.setForeground(Color.WHITE);
        btnRate.setFocusPainted(false);
        btnRate.addActionListener(e -> updateRating());
        ratingPanel.add(btnRate);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton btnClose = new JButton("Close");
        btnClose.setFont(new Font("Arial", Font.BOLD, 13));
        btnClose.setBackground(new Color(158, 158, 158));
        btnClose.setForeground(Color.WHITE);
        btnClose.setPreferredSize(new Dimension(120, 35));
        btnClose.setFocusPainted(false);
        btnClose.addActionListener(e -> dispose());
        buttonPanel.add(btnClose);
        
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        
        JScrollPane scrollDetails = new JScrollPane(detailsPanel);
        scrollDetails.setBorder(null);
        mainPanel.add(scrollDetails, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.add(ratingPanel, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void addInfoRow(JPanel panel, String label, String value) {
        JLabel lblLabel = new JLabel(label);
        lblLabel.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(lblLabel);
        
        JLabel lblValue = new JLabel(value);
        lblValue.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(lblValue);
    }
    
    private void updateRating() {
        int newRating = (Integer) cmbRating.getSelectedItem();
        recipe.setRating(newRating);
        
        if (recipeService.updateRecipe(recipe)) {
            lblRating.setText(newRating + "/5 ⭐");
            JOptionPane.showMessageDialog(this, "Rating updated successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update rating!", 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}