
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class seatSelection extends JFrame {

    private ArrayList<String> selectedSeats = new ArrayList<>();

    private Set<String> unavailableSeats = new HashSet<>(
        Arrays.asList("A3", "A4", "B2", "C5", "D6")
    );

    private JLabel selectedCount;
    private JFrame previousPage;

    Color backgroundColor = new Color(15, 18, 30);
    Color cardColor = new Color(28, 33, 50);
    Color blueColor = new Color(40, 100, 230);
    Color selectedColor = new Color(0, 180, 100);
    Color unavailableColor = new Color(210, 55, 55);

    public seatSelection(JFrame previousPage) {

        this.previousPage = previousPage;

        setTitle("WANDI CINEMA - Seat Selection");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        getContentPane().setBackground(backgroundColor);

        // =========================
        // TOP NAVIGATION
        // =========================

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(20, 28, 50));
        topPanel.setBorder(
            new EmptyBorder(15, 25, 15, 25)
        );

        JButton backButton = new JButton("BACK");

        backButton.setBackground(blueColor);
        backButton.setForeground(Color.WHITE);
        backButton.setFont(new Font("Arial", Font.BOLD, 13));
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        backButton.addActionListener(e -> goBack());

        JLabel titleLabel = new JLabel("WANDI CINEMA");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 25));

        topPanel.add(titleLabel, BorderLayout.WEST);
        topPanel.add(backButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // =========================
        // MAIN PANEL
        // =========================

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(backgroundColor);
        mainPanel.setLayout(new BorderLayout(0, 20));
        mainPanel.setBorder(
            new EmptyBorder(25, 50, 25, 50)
        );

        // HEADING

        JLabel heading = new JLabel("CHOOSE YOUR SEATS");
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitle = new JLabel(
            "Select your preferred seats below"
        );

        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel headingPanel = new JPanel();
        headingPanel.setBackground(backgroundColor);
        headingPanel.setLayout(new BoxLayout(
            headingPanel, BoxLayout.Y_AXIS
        ));

        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(8));
        headingPanel.add(subtitle);

        mainPanel.add(headingPanel, BorderLayout.NORTH);

        // =========================
        // SEAT SELECTION AREA
        // =========================

        JPanel seatContainer = new JPanel(new BorderLayout());
        seatContainer.setBackground(cardColor);
        seatContainer.setBorder(
            new EmptyBorder(25, 50, 25, 50)
        );

        // CINEMA SCREEN

        JPanel screenPanel = new JPanel();
        screenPanel.setBackground(new Color(65, 75, 100));
        screenPanel.setPreferredSize(new Dimension(700, 45));

        JLabel screenLabel = new JLabel("SCREEN");
        screenLabel.setForeground(Color.WHITE);
        screenLabel.setFont(new Font("Arial", Font.BOLD, 16));

        screenPanel.add(screenLabel);

        seatContainer.add(screenPanel, BorderLayout.NORTH);

        // =========================
        // SEAT GRID
        // =========================

        JPanel seatsGrid = new JPanel(
            new GridLayout(5, 6, 20, 18)
        );

        seatsGrid.setBackground(cardColor);
        seatsGrid.setBorder(
            new EmptyBorder(35, 60, 30, 60)
        );

        char rowLetter = 'A';

        for (int r = 0; r < 5; r++) {

            for (int c = 1; c <= 6; c++) {

                String seatName = rowLetter + "" + c;

                JToggleButton seatButton =
                    new JToggleButton(seatName);

                seatButton.setFont(
                    new Font("Arial", Font.BOLD, 13)
                );

                seatButton.setFocusPainted(false);
                seatButton.setBorderPainted(false);
                seatButton.setOpaque(true);

                seatButton.setCursor(
                    new Cursor(Cursor.HAND_CURSOR)
                );

                // UNAVAILABLE SEATS

                if (unavailableSeats.contains(seatName)) {

                    seatButton.setBackground(unavailableColor);
                    seatButton.setForeground(Color.WHITE);
                    seatButton.setEnabled(false);

                    seatButton.setCursor(
                        new Cursor(Cursor.DEFAULT_CURSOR)
                    );

                } else {

                    // AVAILABLE SEATS

                    seatButton.setBackground(Color.WHITE);
                    seatButton.setForeground(Color.BLACK);

                    seatButton.addItemListener(e -> {

                        if (seatButton.isSelected()) {

                            seatButton.setBackground(selectedColor);
                            seatButton.setForeground(Color.WHITE);

                            selectedSeats.add(seatName);

                        } else {

                            seatButton.setBackground(Color.WHITE);
                            seatButton.setForeground(Color.BLACK);

                            selectedSeats.remove(seatName);
                        }

                        updateSelectedCount();
                    });
                }

                seatsGrid.add(seatButton);
            }

            rowLetter++;
        }

        seatContainer.add(seatsGrid, BorderLayout.CENTER);

        mainPanel.add(seatContainer, BorderLayout.CENTER);

        // =========================
        // BOTTOM PANEL
        // =========================

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(backgroundColor);
        bottomPanel.setLayout(new BorderLayout(15, 15));

        // SEAT LEGEND

        JPanel legendPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 25, 10)
        );

        legendPanel.setBackground(backgroundColor);

        addLegend(legendPanel, Color.WHITE, "Available");
        addLegend(legendPanel, selectedColor, "Selected");
        addLegend(legendPanel, unavailableColor, "Unavailable");

        // SELECTED SEATS INFORMATION

        selectedCount = new JLabel("Selected Seats: 0");

        selectedCount.setForeground(Color.WHITE);
        selectedCount.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        JPanel selectionPanel = new JPanel();
        selectionPanel.setBackground(backgroundColor);
        selectionPanel.add(selectedCount);

        // =========================
        // PROCEED BUTTON
        // =========================

        JButton confirmButton = new JButton(
            "PROCEED TO FOOD & DRINKS"
        );

        confirmButton.setPreferredSize(
            new Dimension(320, 50)
        );

        confirmButton.setBackground(blueColor);
        confirmButton.setForeground(Color.WHITE);
        confirmButton.setFont(
            new Font("Arial", Font.BOLD, 15)
        );

        confirmButton.setFocusPainted(false);
        confirmButton.setBorderPainted(false);
        confirmButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        confirmButton.addActionListener(e -> {

            // CHECK SELECTED SEATS

            if (selectedSeats.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please select at least one available seat!",
                    "No Seats Selected",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            // CONFIRM SELECTED SEATS

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Selected Seats: " + selectedSeats
                + "\nTotal Seats: " + selectedSeats.size()
                + "\n\nProceed to Food & Drinks?",
                "Confirm Seats",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                // UPDATE MOVIE TICKET QUANTITY
                // MULTIPLY TICKET PRICE BY SELECTED SEATS

                OrderData.setMovieTicketQuantity(
                    selectedSeats.size()
                );

                // OPEN FOOD AND DRINKS FRAME

                FoodandDrinksFrame foodFrame =
                    new FoodandDrinksFrame(this);

                foodFrame.setVisible(true);

                // HIDE SEAT SELECTION FRAME

                setVisible(false);
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(backgroundColor);
        buttonPanel.add(confirmButton);

        bottomPanel.add(legendPanel, BorderLayout.NORTH);
        bottomPanel.add(selectionPanel, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);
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

    // =========================
    // DEFAULT CONSTRUCTOR
    // =========================

    public seatSelection() {
        this(null);
    }

    // =========================
    // SEAT LEGEND METHOD
    // =========================

    private void addLegend(
        JPanel panel,
        Color color,
        String text
    ) {

        JPanel item = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 7, 0)
        );

        item.setBackground(backgroundColor);

        JPanel colorBox = new JPanel();
        colorBox.setBackground(color);
        colorBox.setPreferredSize(new Dimension(20, 20));

        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.PLAIN, 13));

        item.add(colorBox);
        item.add(label);

        panel.add(item);
    }

    // =========================
    // UPDATE SELECTED SEATS
    // =========================

    private void updateSelectedCount() {

        selectedCount.setText(
            "Selected Seats: " + selectedSeats.size()
            + "  |  " + selectedSeats
        );
    }
}
