
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.awt.event.*;

public class MovieManagementFrame extends JFrame {

    private JFrame previousPage;

    // COLORS
    private final Color backgroundColor = new Color(15, 18, 30);
    private final Color cardColor = new Color(28, 33, 50);
    private final Color blueColor = new Color(40, 100, 230);
    private final Color whiteColor = Color.WHITE;

    // INPUT FIELDS
    private JTextField titleField;
    private JTextArea descriptionArea;
    private JTextField imagePathField;
    private JComboBox<String> cinemaCombo;
    private JTextField showtimesField;

    // TABLE
    private JTable movieTable;
    private DefaultTableModel tableModel;

    private int selectedMovie = -1;

    public MovieManagementFrame(JFrame previousPage) {

        this.previousPage = previousPage;

        setTitle("WANDI CINEMA - Movie Management");
        setSize(1250, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(backgroundColor);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(blueColor);
        header.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel heading = new JLabel("MOVIE MANAGEMENT");
        heading.setForeground(whiteColor);
        heading.setFont(new Font("Arial", Font.BOLD, 25));

        JButton backButton = new JButton("BACK");
        styleButton(backButton, new Color(45, 50, 70));

        backButton.addActionListener(e -> goBack());

        header.add(heading, BorderLayout.WEST);
        header.add(backButton, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(backgroundColor);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // INPUT PANEL
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));
        inputPanel.setBackground(cardColor);
        inputPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        inputPanel.setPreferredSize(new Dimension(350, 600));

        JLabel formTitle = new JLabel("EDIT MOVIE");
        formTitle.setFont(new Font("Arial", Font.BOLD, 20));
        formTitle.setForeground(whiteColor);

        inputPanel.add(formTitle);
        inputPanel.add(Box.createVerticalStrut(20));

        // MOVIE TITLE
        addLabel(inputPanel, "Movie Title");
        titleField = new JTextField();
        addInput(inputPanel, titleField);

        // DESCRIPTION
        addLabel(inputPanel, "Description");

        descriptionArea = new JTextArea(4, 20);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane descriptionScroll = new JScrollPane(descriptionArea);
        descriptionScroll.setMaximumSize(new Dimension(310, 100));
        descriptionScroll.setAlignmentX(Component.LEFT_ALIGNMENT);

        inputPanel.add(descriptionScroll);
        inputPanel.add(Box.createVerticalStrut(15));

        // POSTER PATH
        addLabel(inputPanel, "Poster Image");

        JPanel imagePanel = new JPanel(new BorderLayout(5, 0));
        imagePanel.setBackground(cardColor);
        imagePanel.setMaximumSize(new Dimension(310, 35));
        imagePanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        imagePathField = new JTextField();

        JButton browseButton = new JButton("Browse");
        styleButton(browseButton, blueColor);

        browseButton.addActionListener(e -> browseImage());

        imagePanel.add(imagePathField, BorderLayout.CENTER);
        imagePanel.add(browseButton, BorderLayout.EAST);

        inputPanel.add(imagePanel);
        inputPanel.add(Box.createVerticalStrut(15));

        // CINEMA NUMBER
        addLabel(inputPanel, "Cinema Number");

        cinemaCombo = new JComboBox<>(new String[]{
            "Cinema 1",
            "Cinema 2"
        });

        cinemaCombo.setMaximumSize(new Dimension(310, 35));
        cinemaCombo.setAlignmentX(Component.LEFT_ALIGNMENT);

        inputPanel.add(cinemaCombo);
        inputPanel.add(Box.createVerticalStrut(15));

        // SHOWTIMES
        addLabel(inputPanel, "Showtimes");

        showtimesField = new JTextField();
        addInput(inputPanel, showtimesField);

        JLabel timeHint = new JLabel(
            "<html>Example: 10:00 AM, 1:00 PM, 4:00 PM</html>"
        );

        timeHint.setForeground(Color.LIGHT_GRAY);
        timeHint.setFont(new Font("Arial", Font.PLAIN, 11));
        timeHint.setAlignmentX(Component.LEFT_ALIGNMENT);

        inputPanel.add(timeHint);
        inputPanel.add(Box.createVerticalStrut(20));

        // BUTTONS
        JButton updateButton = new JButton("UPDATE MOVIE");
        JButton deleteButton = new JButton("DELETE MOVIE");
        JButton clearButton = new JButton("CLEAR");

        styleButton(updateButton, blueColor);
        styleButton(deleteButton, new Color(190, 45, 55));
        styleButton(clearButton, new Color(70, 75, 90));

        updateButton.addActionListener(e -> updateMovie());
        deleteButton.addActionListener(e -> deleteMovie());
        clearButton.addActionListener(e -> clearFields());

        inputPanel.add(updateButton);
        inputPanel.add(Box.createVerticalStrut(10));
        inputPanel.add(deleteButton);
        inputPanel.add(Box.createVerticalStrut(10));
        inputPanel.add(clearButton);

        // TABLE PANEL
        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        tablePanel.setBackground(backgroundColor);

        JLabel tableTitle = new JLabel("EXISTING MOVIES");
        tableTitle.setForeground(whiteColor);
        tableTitle.setFont(new Font("Arial", Font.BOLD, 20));

        tablePanel.add(tableTitle, BorderLayout.NORTH);

        // TABLE MODEL
        tableModel = new DefaultTableModel(
            new String[]{
                "Movie Title",
                "Description",
                "Poster Path",
                "Cinema",
                "Showtimes"
            }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        movieTable = new JTable(tableModel);
        movieTable.setRowHeight(35);
        movieTable.setFont(new Font("Arial", Font.PLAIN, 12));
        movieTable.setSelectionBackground(blueColor);
        movieTable.setSelectionForeground(Color.WHITE);

        movieTable.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        JScrollPane tableScroll = new JScrollPane(movieTable);

        tablePanel.add(tableScroll, BorderLayout.CENTER);

        // SELECT MOVIE
        movieTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = movieTable.getSelectedRow();

                if (row != -1) {

                    selectedMovie =
                        movieTable.convertRowIndexToModel(row);

                    loadSelectedMovie();
                }
            }
        });

        mainPanel.add(inputPanel, BorderLayout.WEST);
        mainPanel.add(tablePanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        loadMovies();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                goBack();
            }
        });

        setVisible(true);
    }

    // LABEL
    private void addLabel(JPanel panel, String text) {

        JLabel label = new JLabel(text);
        label.setForeground(whiteColor);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
    }

    // INPUT
    private void addInput(JPanel panel, JTextField field) {

        field.setMaximumSize(new Dimension(310, 35));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(field);
        panel.add(Box.createVerticalStrut(15));
    }

    // BUTTON STYLE
    private void styleButton(JButton button, Color color) {

        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 15, 10, 15));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // BROWSE IMAGE
    private void browseImage() {

        JFileChooser chooser = new JFileChooser();

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {

            File file = chooser.getSelectedFile();

            imagePathField.setText(file.getAbsolutePath());
        }
    }

    // LOAD MOVIES INTO TABLE
    private void loadMovies() {

        tableModel.setRowCount(0);

        for (MovieData.Movie movie : MovieData.movies) {

            String showtimes = String.join(
                ", ",
                movie.showtimes
            );

            tableModel.addRow(new Object[]{
                movie.title,
                movie.description,
                movie.imagePath,
                "Cinema " + movie.cinemaNumber,
                showtimes
            });
        }
    }

    // LOAD SELECTED MOVIE
    private void loadSelectedMovie() {

        if (selectedMovie < 0 ||
            selectedMovie >= MovieData.movies.size()) {
            return;
        }

        MovieData.Movie movie = MovieData.movies.get(selectedMovie);

        titleField.setText(movie.title);
        descriptionArea.setText(movie.description);
        imagePathField.setText(movie.imagePath);

        cinemaCombo.setSelectedIndex(
            movie.cinemaNumber == MovieData.CINEMA_2 ? 1 : 0
        );

        showtimesField.setText(
            String.join(", ", movie.showtimes)
        );
    }

    // UPDATE MOVIE
    private void updateMovie() {

        if (selectedMovie == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Please select a movie first."
            );

            return;
        }

        String title = titleField.getText().trim();
        String description = descriptionArea.getText().trim();
        String imagePath = imagePathField.getText().trim();
        String showtimesText = showtimesField.getText().trim();

        if (title.isEmpty() ||
            description.isEmpty() ||
            imagePath.isEmpty() ||
            showtimesText.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please complete all movie information."
            );

            return;
        }

        File imageFile = new File(imagePath);

        if (!imageFile.exists() || !imageFile.isFile()) {

            JOptionPane.showMessageDialog(
                this,
                "Poster image does not exist."
            );

            return;
        }

        ArrayList<String> showtimes = new ArrayList<>();

        for (String time : showtimesText.split(",")) {

            String trimmedTime = time.trim();

            if (!trimmedTime.isEmpty()) {
                showtimes.add(trimmedTime);
            }
        }

        if (showtimes.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter at least one showtime."
            );

            return;
        }

        int cinemaNumber =
            cinemaCombo.getSelectedIndex() + 1;

        MovieData.Movie movie = MovieData.movies.get(selectedMovie);

        movie.title = title;
        movie.description = description;
        movie.imagePath = imagePath;
        movie.cinemaNumber = cinemaNumber;
        movie.showtimes = showtimes;

        loadMovies();
        clearFields();

        JOptionPane.showMessageDialog(
            this,
            "Movie information updated successfully!"
        );

    }

    // DELETE MOVIE
    private void deleteMovie() {

        if (selectedMovie == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Please select a movie first."
            );

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this movie?",
            "Delete Movie",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            MovieData.movies.remove(selectedMovie);

            loadMovies();
            clearFields();

            JOptionPane.showMessageDialog(
                this,
                "Movie deleted successfully!"
            );
        }
    }

    // CLEAR INPUTS
    private void clearFields() {

        titleField.setText("");
        descriptionArea.setText("");
        imagePathField.setText("");
        showtimesField.setText("");

        cinemaCombo.setSelectedIndex(0);

        selectedMovie = -1;
        movieTable.clearSelection();
    }

    // BACK
    private void goBack() {

        if (previousPage != null) {

            previousPage.setVisible(true);

            if (previousPage instanceof AdminDashboardFrame) {

                ((AdminDashboardFrame) previousPage).updateMovieCount();
            }
        }

        dispose();
    }
}
