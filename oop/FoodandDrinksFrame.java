
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;

class FoodandDrinksFrame extends JFrame {

    private JFrame previousPage;

    private int total = 0;
    private JLabel totalLabel;

    private ArrayList<String> selectedItems = new ArrayList<>();

    Color backgroundColor = new Color(15, 18, 30);
    Color cardColor = new Color(28, 33, 50);
    Color blueColor = new Color(40, 100, 230);
    Color selectedColor = new Color(0, 180, 100);

    public FoodandDrinksFrame(JFrame previousPage) {

        this.previousPage = previousPage;

        setTitle("WANDI CINEMA - Food & Drinks");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        // =========================
        // TOP HEADER PANEL
        // =========================

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(20, 28, 50));
        topPanel.setBorder(new EmptyBorder(15, 25, 15, 25));

        JLabel title = new JLabel("WANDI CINEMA");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(Color.WHITE);

        JButton backButton = new JButton("BACK");
        backButton.setBackground(blueColor);
        backButton.setForeground(Color.WHITE);
        backButton.setFont(new Font("Arial", Font.BOLD, 13));
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        backButton.addActionListener(e -> goBack());

        topPanel.add(title, BorderLayout.WEST);
        topPanel.add(backButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // =========================
        // MAIN PANEL
        // =========================

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(backgroundColor);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("FOOD & DRINKS");
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
            "Choose your favorite snacks and drinks"
        );

        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(heading);
        mainPanel.add(Box.createVerticalStrut(8));
        mainPanel.add(subtitle);
        mainPanel.add(Box.createVerticalStrut(25));

        // =========================
        // FOOD ITEMS PANEL
        // =========================

        JPanel foodPanel = new JPanel(new GridLayout(3, 1, 15, 15));

        foodPanel.setBackground(backgroundColor);
        foodPanel.setMaximumSize(new Dimension(650, 240));

        JToggleButton popcorn = createFoodToggleButton(
            "REGULAR POPCORN - P99.00",
            "Regular Popcorn",
            99
        );

        JToggleButton largePopcorn = createFoodToggleButton(
            "LARGE POPCORN W/ DRINKS - P129.00",
            "Large Popcorn with Drinks",
            129
        );

        JToggleButton bundle = createFoodToggleButton(
            "BUNDLE - P299.00",
            "Bundle",
            299
        );

        foodPanel.add(popcorn);
        foodPanel.add(largePopcorn);
        foodPanel.add(bundle);

        mainPanel.add(foodPanel);
        mainPanel.add(Box.createVerticalStrut(25));

        // =========================
        // FOOD SUBTOTAL
        // =========================

        totalLabel = new JLabel("FOOD SUBTOTAL: P0.00");

        totalLabel.setForeground(Color.WHITE);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 22));
        totalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainPanel.add(totalLabel);
        mainPanel.add(Box.createVerticalStrut(20));

        // =========================
        // CHECKOUT BUTTON
        // =========================

        JButton checkoutButton = new JButton("PROCEED TO CHECKOUT");

        checkoutButton.setPreferredSize(new Dimension(300, 50));
        checkoutButton.setMaximumSize(new Dimension(300, 50));

        checkoutButton.setBackground(blueColor);
        checkoutButton.setForeground(Color.WHITE);
        checkoutButton.setFont(new Font("Arial", Font.BOLD, 15));
        checkoutButton.setFocusPainted(false);
        checkoutButton.setBorderPainted(false);
        checkoutButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        checkoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        checkoutButton.addActionListener(e -> {

            // ADD SELECTED FOOD TO ORDERDATA
            for (String item : selectedItems) {

                switch (item) {

                    case "Regular Popcorn":
                        OrderData.addFood("Regular Popcorn", 99);
                        break;

                    case "Large Popcorn with Drinks":
                        OrderData.addFood(
                            "Large Popcorn with Drinks", 129
                        );
                        break;

                    case "Bundle":
                        OrderData.addFood("Bundle", 299);
                        break;
                }
            }

            // OPEN ORDER SUMMARY
            OrderSummaryFrame summary =
                new OrderSummaryFrame(this);

            summary.setVisible(true);
            setVisible(false);
        });

        mainPanel.add(checkoutButton);

        add(mainPanel, BorderLayout.CENTER);
    }

    // =========================
    // FOOD BUTTON METHOD
    // =========================

    private JToggleButton createFoodToggleButton(
        String text,
        String foodName,
        int price
    ) {

        JToggleButton button = new JToggleButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setFocusPainted(false);
        button.setBackground(cardColor);
        button.setForeground(Color.WHITE);

        button.setBorder(
            new LineBorder(blueColor, 2, true)
        );

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addItemListener(e -> {

            if (button.isSelected()) {

                button.setBackground(selectedColor);
                button.setForeground(Color.WHITE);

                total += price;
                selectedItems.add(foodName);

            } else {

                button.setBackground(cardColor);
                button.setForeground(Color.WHITE);

                total -= price;
                selectedItems.remove(foodName);
            }

            totalLabel.setText(
                "FOOD SUBTOTAL: P" + total + ".00"
            );
        });

        return button;
    }

    // =========================
    // BACK NAVIGATION
    // =========================

    private void goBack() {

        if (previousPage != null) {
            previousPage.setVisible(true);
        } else {
            new MyFrame().setVisible(true);
        }

        dispose();
    }

    // DEFAULT CONSTRUCTOR
    public FoodandDrinksFrame() {
        this(null);
    }

    // =========================
    // MAIN METHOD
    // =========================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new FoodandDrinksFrame().setVisible(true);
        });
    }
}
