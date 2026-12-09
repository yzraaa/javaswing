
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.File;

public class Secm extends JFrame {

    // COLORS
    Color bg = new Color(15, 18, 30);
    Color card = new Color(28, 33, 50);
    Color blue = new Color(40, 100, 230);

    private JFrame previousPage;
    private MovieData.Movie movie;

    public Secm(JFrame previousPage) {

        this.previousPage = previousPage;

        // GET SECOND MOVIE
        if (MovieData.movies.size() <= 1) {

            JOptionPane.showMessageDialog(
                null,
                "Second movie information is unavailable."
            );

            dispose();
            return;
        }

        movie = MovieData.movies.get(1);

        setTitle("WANDI CINEMA | " + movie.title);
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        // NAVIGATION BAR

        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(new Color(20, 28, 50));
        navbar.setBorder(new EmptyBorder(15, 30, 15, 30));

        JLabel logo = new JLabel("WANDI CINEMA");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 30));

        JButton backButton = new JButton("BACK");
        backButton.setBackground(blue);
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);

        backButton.addActionListener(e -> goBack());

        navbar.add(logo, BorderLayout.WEST);
        navbar.add(backButton, BorderLayout.EAST);

        // MAIN PANEL

        JPanel main = new JPanel(new BorderLayout(30, 0));
        main.setBackground(bg);
        main.setBorder(new EmptyBorder(35, 45, 35, 45));

        // POSTER

        JPanel posterPanel = new JPanel(new BorderLayout());
        posterPanel.setBackground(card);
        posterPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        posterPanel.setPreferredSize(new Dimension(310, 480));

        File imageFile = new File(movie.imagePath);

        if (imageFile.exists()) {

            ImageIcon original = new ImageIcon(movie.imagePath);

            Image scaled = original.getImage().getScaledInstance(
                280, 450, Image.SCALE_SMOOTH
            );

            posterPanel.add(
                new JLabel(new ImageIcon(scaled)),
                BorderLayout.CENTER
            );

        } else {

            JLabel error = new JLabel("Poster not found");
            error.setForeground(Color.WHITE);
            posterPanel.add(error, BorderLayout.CENTER);
        }

        // MOVIE INFORMATION

        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(bg);
        rightPanel.setLayout(new BorderLayout(0, 20));

        JPanel descriptionPanel = new JPanel();
        descriptionPanel.setBackground(card);
        descriptionPanel.setLayout(new BoxLayout(
            descriptionPanel, BoxLayout.Y_AXIS
        ));

        descriptionPanel.setBorder(
            new EmptyBorder(25, 30, 25, 30)
        );

        JLabel status = new JLabel("NOW SHOWING");
        status.setForeground(blue);
        status.setFont(new Font("Arial", Font.BOLD, 15));

        JLabel title = new JLabel(movie.title);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 32));

        JLabel genre = new JLabel("Genre: Action, Comedy");
        genre.setForeground(Color.LIGHT_GRAY);
        genre.setFont(new Font("Arial", Font.PLAIN, 16));

        JLabel director = new JLabel("Directed by: Director Name");
        director.setForeground(Color.LIGHT_GRAY);
        director.setFont(new Font("Arial", Font.PLAIN, 16));

        JLabel about = new JLabel("ABOUT THE MOVIE");
        about.setForeground(Color.WHITE);
        about.setFont(new Font("Arial", Font.BOLD, 18));

        JTextArea synopsis = new JTextArea(movie.description);

        synopsis.setForeground(Color.LIGHT_GRAY);
        synopsis.setBackground(card);
        synopsis.setFont(new Font("Arial", Font.PLAIN, 15));
        synopsis.setLineWrap(true);
        synopsis.setWrapStyleWord(true);
        synopsis.setEditable(false);
        synopsis.setFocusable(false);
        synopsis.setOpaque(false);
        synopsis.setMaximumSize(new Dimension(650, 100));

        descriptionPanel.add(status);
        descriptionPanel.add(Box.createVerticalStrut(15));
        descriptionPanel.add(title);
        descriptionPanel.add(Box.createVerticalStrut(20));
        descriptionPanel.add(genre);
        descriptionPanel.add(Box.createVerticalStrut(12));
        descriptionPanel.add(director);
        descriptionPanel.add(Box.createVerticalStrut(30));
        descriptionPanel.add(about);
        descriptionPanel.add(Box.createVerticalStrut(15));
        descriptionPanel.add(synopsis);

        // BOOKING PANEL

        JPanel bookingPanel = new JPanel();
        bookingPanel.setBackground(card);
        bookingPanel.setLayout(new BoxLayout(
            bookingPanel, BoxLayout.Y_AXIS
        ));

        bookingPanel.setBorder(
            new EmptyBorder(20, 25, 20, 25)
        );

        JLabel bookingTitle = new JLabel("YOUR BOOKING SCHEDULE");
        bookingTitle.setForeground(Color.WHITE);
        bookingTitle.setFont(new Font("Arial", Font.BOLD, 20));

        // ASSIGNED CINEMA

        JLabel cinemaLabel = new JLabel(
            "CINEMA NUMBER: " + movie.cinemaNumber
        );

        cinemaLabel.setForeground(new Color(100, 160, 255));
        cinemaLabel.setFont(new Font("Arial", Font.BOLD, 16));

        // SELECTED SHOWTIME

        JLabel timeLabel = new JLabel(
            "SHOWTIME: " + MyFrame.selectedShowtime
        );

        timeLabel.setForeground(Color.LIGHT_GRAY);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 16));

        // PROCEED BUTTON

        JButton bookButton = new JButton("PROCEED TO SEATS");

        bookButton.setBackground(blue);
        bookButton.setForeground(Color.WHITE);
        bookButton.setFont(new Font("Arial", Font.BOLD, 16));
        bookButton.setFocusPainted(false);
        bookButton.setBorderPainted(false);

        bookButton.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 45)
        );

        bookButton.addActionListener(e -> {

            // VALIDATE SELECTED SCHEDULE

            if (MyFrame.selectedShowtime == null ||
                MyFrame.selectedCinemaNumber != movie.cinemaNumber ||
                movie.showtimes == null ||
                !movie.showtimes.contains(MyFrame.selectedShowtime)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please return to the homepage and select an available showtime.",
                    "Invalid Schedule",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Movie: " + movie.title + "\n" +
                "Cinema: " + movie.cinemaNumber + "\n" +
                "Showtime: " + MyFrame.selectedShowtime +
                "\n\nProceed to seat selection?",
                "Confirm Booking",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                seatSelection seats = new seatSelection(this);

                seats.setVisible(true);
                setVisible(false);
            }
        });

        bookingPanel.add(bookingTitle);
        bookingPanel.add(Box.createVerticalStrut(20));
        bookingPanel.add(cinemaLabel);
        bookingPanel.add(Box.createVerticalStrut(15));
        bookingPanel.add(timeLabel);
        bookingPanel.add(Box.createVerticalStrut(25));
        bookingPanel.add(bookButton);

        rightPanel.add(descriptionPanel, BorderLayout.CENTER);
        rightPanel.add(bookingPanel, BorderLayout.SOUTH);

        main.add(posterPanel, BorderLayout.WEST);
        main.add(rightPanel, BorderLayout.CENTER);

        // FOOTER

        JPanel footer = new JPanel();
        footer.setBackground(new Color(20, 28, 50));

        JLabel footerText = new JLabel(
            "© 2026 WANDI CINEMA | ALL RIGHTS RESERVED"
        );

        footerText.setForeground(Color.LIGHT_GRAY);
        footer.add(footerText);

        add(navbar, BorderLayout.NORTH);
        add(main, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

    }

    // BACK TO PREVIOUS PAGE

    private void goBack() {

        if (previousPage != null) {
            previousPage.setVisible(true);
        } else {
            new MyFrame();
        }

        dispose();
    }

    // DEFAULT CONSTRUCTOR

    public Secm() {
        this(null);
    }
}
