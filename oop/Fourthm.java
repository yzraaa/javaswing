
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class Fourthm extends JFrame {

    Color bg = new Color(15, 18, 30);
    Color card = new Color(28, 33, 50);
    Color blue = new Color(40, 100, 230);

    private JFrame previousPage;
    private MovieData.Movie movie;

    public Fourthm(JFrame previousPage) {

        this.previousPage = previousPage;

        // GET THE FOURTH MOVIE
        if (MovieData.movies.size() <= 3) {
            JOptionPane.showMessageDialog(
                null,
                "Movie information is unavailable.",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
            dispose();
            return;
        }

        movie = MovieData.movies.get(3);

        setTitle("WANDI CINEMA | " + movie.title);
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        // NAVIGATION BAR

        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(new Color(20, 28, 50));
        navbar.setPreferredSize(new Dimension(1200, 85));
        navbar.setBorder(new EmptyBorder(10, 30, 10, 30));

        JLabel logo = new JLabel("WANDI CINEMA");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 30));

        JButton backButton = new JButton("BACK");
        backButton.setPreferredSize(new Dimension(110, 40));
        backButton.setBackground(blue);
        backButton.setForeground(Color.WHITE);
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        backButton.addActionListener(e -> goBack());

        navbar.add(logo, BorderLayout.WEST);
        navbar.add(backButton, BorderLayout.EAST);

        // MAIN CONTENT

        JPanel mainPanel = new JPanel(new BorderLayout(30, 0));
        mainPanel.setBackground(bg);
        mainPanel.setBorder(new EmptyBorder(40, 50, 30, 50));

        // MOVIE POSTER

        JPanel posterPanel = new JPanel(new BorderLayout());
        posterPanel.setBackground(card);
        posterPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        posterPanel.setPreferredSize(new Dimension(310, 480));

        ImageIcon original = new ImageIcon(movie.imagePath);

        if (original.getIconWidth() > 0) {

            Image scaled = original.getImage().getScaledInstance(
                280, 450, Image.SCALE_SMOOTH
            );

            JLabel poster = new JLabel(new ImageIcon(scaled));
            poster.setHorizontalAlignment(SwingConstants.CENTER);

            posterPanel.add(poster, BorderLayout.CENTER);

        } else {

            JLabel error = new JLabel("Poster not found");
            error.setForeground(Color.WHITE);
            posterPanel.add(error, BorderLayout.CENTER);
        }

        // MOVIE INFORMATION

        JPanel infoPanel = new JPanel();
        infoPanel.setBackground(card);
        infoPanel.setLayout(new BoxLayout(
            infoPanel, BoxLayout.Y_AXIS
        ));

        infoPanel.setBorder(new EmptyBorder(25, 30, 25, 30));

        JLabel nowShowing = new JLabel("NOW SHOWING");
        nowShowing.setForeground(blue);
        nowShowing.setFont(new Font("Arial", Font.BOLD, 15));

        JLabel movieTitle = new JLabel(movie.title);
        movieTitle.setForeground(Color.WHITE);
        movieTitle.setFont(new Font("Arial", Font.BOLD, 32));

        JLabel genre = new JLabel("GENRE: Adventure, Drama");
        genre.setForeground(Color.LIGHT_GRAY);
        genre.setFont(new Font("Arial", Font.PLAIN, 16));

        JLabel director = new JLabel("DIRECTED BY: Director Name");
        director.setForeground(Color.LIGHT_GRAY);
        director.setFont(new Font("Arial", Font.PLAIN, 16));

        JLabel cinemaLabel = new JLabel(
            "CINEMA NUMBER: " + movie.cinemaNumber
        );
        cinemaLabel.setForeground(Color.LIGHT_GRAY);
        cinemaLabel.setFont(new Font("Arial", Font.BOLD, 16));

        JLabel showtimeLabel = new JLabel(
            "SHOWTIME: " + MyFrame.selectedShowtime
        );
        showtimeLabel.setForeground(Color.LIGHT_GRAY);
        showtimeLabel.setFont(new Font("Arial", Font.BOLD, 16));

        JLabel descriptionTitle = new JLabel("ABOUT THE MOVIE");
        descriptionTitle.setForeground(Color.WHITE);
        descriptionTitle.setFont(new Font("Arial", Font.BOLD, 18));

        JTextArea description = new JTextArea(movie.description);

        description.setForeground(Color.LIGHT_GRAY);
        description.setBackground(card);
        description.setFont(new Font("Arial", Font.PLAIN, 15));
        description.setLineWrap(true);
        description.setWrapStyleWord(true);
        description.setEditable(false);
        description.setFocusable(false);
        description.setOpaque(false);
        description.setMaximumSize(new Dimension(650, 120));

        infoPanel.add(nowShowing);
        infoPanel.add(Box.createVerticalStrut(15));
        infoPanel.add(movieTitle);
        infoPanel.add(Box.createVerticalStrut(20));
        infoPanel.add(genre);
        infoPanel.add(Box.createVerticalStrut(12));
        infoPanel.add(director);
        infoPanel.add(Box.createVerticalStrut(20));
        infoPanel.add(cinemaLabel);
        infoPanel.add(Box.createVerticalStrut(12));
        infoPanel.add(showtimeLabel);
        infoPanel.add(Box.createVerticalStrut(35));
        infoPanel.add(descriptionTitle);
        infoPanel.add(Box.createVerticalStrut(15));
        infoPanel.add(description);

        // BOOKING SECTION

        JPanel bookingPanel = new JPanel();
        bookingPanel.setBackground(card);
        bookingPanel.setLayout(new BoxLayout(
            bookingPanel, BoxLayout.Y_AXIS
        ));

        bookingPanel.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel bookingTitle = new JLabel("BOOK YOUR TICKETS");
        bookingTitle.setForeground(Color.WHITE);
        bookingTitle.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel cinemaInfo = new JLabel(
            "Assigned Cinema: Cinema " + movie.cinemaNumber
        );
        cinemaInfo.setForeground(Color.LIGHT_GRAY);
        cinemaInfo.setFont(new Font("Arial", Font.PLAIN, 15));

        JLabel timeInfo = new JLabel(
            "Selected Showtime: " + MyFrame.selectedShowtime
        );
        timeInfo.setForeground(Color.LIGHT_GRAY);
        timeInfo.setFont(new Font("Arial", Font.PLAIN, 15));

        JButton bookButton = new JButton("PROCEED TO SEATS");

        bookButton.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 50)
        );

        bookButton.setBackground(blue);
        bookButton.setForeground(Color.WHITE);
        bookButton.setFont(new Font("Arial", Font.BOLD, 17));
        bookButton.setFocusPainted(false);
        bookButton.setBorderPainted(false);
        bookButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        bookButton.addActionListener(e -> {

            // VALIDATE SELECTED CINEMA AND SHOWTIME

            if (MyFrame.selectedShowtime == null ||
                MyFrame.selectedCinemaNumber != movie.cinemaNumber ||
                movie.showtimes == null ||
                !movie.showtimes.contains(MyFrame.selectedShowtime)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Invalid booking schedule. Please return to the homepage and select a showtime.",
                    "Invalid Booking",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Movie: " + movie.title + "\n" +
                "Cinema: Cinema " + movie.cinemaNumber + "\n" +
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
        bookingPanel.add(cinemaInfo);
        bookingPanel.add(Box.createVerticalStrut(12));
        bookingPanel.add(timeInfo);
        bookingPanel.add(Box.createVerticalStrut(25));
        bookingPanel.add(bookButton);

        // RIGHT SIDE CONTENT

        JPanel rightPanel = new JPanel(new BorderLayout(0, 20));
        rightPanel.setBackground(bg);

        rightPanel.add(infoPanel, BorderLayout.CENTER);
        rightPanel.add(bookingPanel, BorderLayout.SOUTH);

        mainPanel.add(posterPanel, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.CENTER);

        // FOOTER

        JPanel footer = new JPanel();
        footer.setBackground(new Color(20, 28, 50));
        footer.setPreferredSize(new Dimension(1200, 40));

        JLabel footerText = new JLabel(
            "© 2026 WANDI CINEMA | ALL RIGHTS RESERVED"
        );

        footerText.setForeground(Color.LIGHT_GRAY);
        footerText.setFont(new Font("Arial", Font.PLAIN, 11));

        footer.add(footerText);

        // ADD TO FRAME

        add(navbar, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }

    // BACK NAVIGATION

    private void goBack() {

        if (previousPage != null) {
            previousPage.setVisible(true);
        } else {
            new MyFrame().setVisible(true);
        }

        dispose();
    }

    // DEFAULT CONSTRUCTOR

    public Fourthm() {
        this(null);
    }
}
