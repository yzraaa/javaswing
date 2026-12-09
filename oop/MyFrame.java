
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.swing.*;
import javax.swing.border.*;

public class MyFrame extends JFrame {

    // COLORS
    Color backgroundColor = new Color(15, 18, 30);
    Color cardColor = new Color(28, 33, 50);
    Color blueColor = new Color(40, 100, 230);

    private JPanel moviePanel;

    // SELECTED BOOKING SCHEDULE
    public static int selectedCinemaNumber;
    public static String selectedShowtime;

    // TICKET TYPES AND PRICES
    String[] ticketTypes = {
        "Regular - ₱200",
        "Student - ₱150",
        "Senior - ₱150"
    };

    public MyFrame() {

        setTitle("WANDI CINEMA");
        setSize(1400, 850);
        setMinimumSize(new Dimension(900, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(backgroundColor);

        // NAVIGATION BAR
        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(new Color(20, 28, 50));
        navbar.setPreferredSize(new Dimension(1400, 90));
        navbar.setBorder(new EmptyBorder(10, 35, 10, 35));

        JLabel logo = new JLabel("WANDI CINEMA");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 30));

        JButton adminButton = new JButton("LOG-IN AS ADMIN");
        adminButton.setFont(new Font("Arial", Font.BOLD, 13));
        adminButton.setForeground(Color.WHITE);
        adminButton.setBackground(blueColor);
        adminButton.setFocusPainted(false);
        adminButton.setBorderPainted(false);
        adminButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        adminButton.setPreferredSize(new Dimension(170, 42));

        adminButton.addActionListener(e -> {
            new admin(this);
            setVisible(false);
        });

        navbar.add(logo, BorderLayout.WEST);
        navbar.add(adminButton, BorderLayout.EAST);

        // MAIN CONTENT
        JPanel mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setBackground(backgroundColor);
        mainPanel.setBorder(new EmptyBorder(30, 35, 30, 35));

        // HEADING
        JPanel headingPanel = new JPanel();
        headingPanel.setBackground(backgroundColor);
        headingPanel.setLayout(
            new BoxLayout(headingPanel, BoxLayout.Y_AXIS)
        );

        JLabel heading = new JLabel("NOW SHOWING");
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 32));

        JLabel subtitle = new JLabel(
            "Choose your favorite movie and book your tickets."
        );
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));

        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(8));
        headingPanel.add(subtitle);

        // MOVIE PANEL
        moviePanel = new JPanel(new GridLayout(0, 5, 20, 20));
        moviePanel.setBackground(backgroundColor);

        JScrollPane scrollPane = new JScrollPane(moviePanel);
        scrollPane.setBorder(null);
        scrollPane.setBackground(backgroundColor);
        scrollPane.getViewport().setBackground(backgroundColor);
        scrollPane.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );
        scrollPane.getVerticalScrollBar().setUnitIncrement(20);

        mainPanel.add(headingPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // FOOTER
        JPanel footer = new JPanel();
        footer.setBackground(new Color(20, 28, 50));
        footer.setPreferredSize(new Dimension(1400, 45));

        JLabel footerText = new JLabel(
            "© 2026 WANDI CINEMA | ALL RIGHTS RESERVED"
        );
        footerText.setForeground(Color.LIGHT_GRAY);
        footerText.setFont(new Font("Arial", Font.PLAIN, 11));

        footer.add(footerText);

        // ADD COMPONENTS
        add(navbar, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        // LOAD MOVIES
        refreshMovies();

        // REFRESH WHEN RETURNING TO HOMEPAGE
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowActivated(WindowEvent e) {
                refreshMovies();
            }
        });

        setVisible(true);
    }

    // REFRESH MOVIES FROM MOVIEDATA
    private void refreshMovies() {

        moviePanel.removeAll();

        if (MovieData.movies.isEmpty()) {

            JLabel emptyLabel = new JLabel("NO MOVIES AVAILABLE");
            emptyLabel.setForeground(Color.WHITE);
            emptyLabel.setFont(new Font("Arial", Font.BOLD, 22));
            emptyLabel.setHorizontalAlignment(SwingConstants.CENTER);

            moviePanel.add(emptyLabel);

        } else {

            for (int i = 0; i < MovieData.movies.size(); i++) {
                MovieData.Movie movie = MovieData.movies.get(i);
                createMovieCard(movie, i);
            }
        }

        moviePanel.revalidate();
        moviePanel.repaint();
    }

    // CREATE MOVIE CARD
    private void createMovieCard(MovieData.Movie movie, int index) {

        JPanel card = new JPanel();
        card.setBackground(cardColor);
        card.setLayout(new BorderLayout(0, 10));
        card.setPreferredSize(new Dimension(230, 550));

        card.setBorder(new CompoundBorder(
            new LineBorder(new Color(55, 65, 90), 1, true),
            new EmptyBorder(10, 10, 15, 10)
        ));

        // MOVIE POSTER
        JLabel poster = new JLabel();
        poster.setPreferredSize(new Dimension(210, 280));
        poster.setHorizontalAlignment(SwingConstants.CENTER);

        File imageFile = new File(movie.imagePath);

        if (imageFile.exists()) {

            ImageIcon original = new ImageIcon(movie.imagePath);

            Image scaled = original.getImage().getScaledInstance(
                210,
                280,
                Image.SCALE_SMOOTH
            );

            poster.setIcon(new ImageIcon(scaled));

        } else {
            poster.setText("POSTER NOT FOUND");
            poster.setForeground(Color.LIGHT_GRAY);
        }

        // MOVIE INFORMATION
        JPanel info = new JPanel();
        info.setBackground(cardColor);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));

        JLabel movieTitle = new JLabel(movie.title);
        movieTitle.setForeground(Color.WHITE);
        movieTitle.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel description = new JLabel(
            "<html>" + movie.description + "</html>"
        );
        description.setForeground(Color.LIGHT_GRAY);
        description.setFont(new Font("Arial", Font.PLAIN, 11));

        // ASSIGNED CINEMA
        JLabel cinemaLabel = new JLabel(
            "CINEMA " + movie.cinemaNumber
        );
        cinemaLabel.setForeground(new Color(100, 160, 255));
        cinemaLabel.setFont(new Font("Arial", Font.BOLD, 13));

        // SHOWTIME SELECTION
        JLabel showtimeHeading = new JLabel("SELECT SHOWTIME");
        showtimeHeading.setForeground(Color.WHITE);
        showtimeHeading.setFont(new Font("Arial", Font.BOLD, 12));

        JComboBox<String> showtimeComboBox = new JComboBox<>();
        showtimeComboBox.addItem("Select Showtime");

        if (movie.showtimes != null) {
            for (String time : movie.showtimes) {
                showtimeComboBox.addItem(time);
            }
        }

        showtimeComboBox.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 35)
        );

        boolean hasShowtimes =
            movie.showtimes != null && !movie.showtimes.isEmpty();

        showtimeComboBox.setEnabled(hasShowtimes);

        // TICKET TYPE
        JLabel priceHeading = new JLabel("SELECT TICKET TYPE");
        priceHeading.setForeground(new Color(100, 160, 255));
        priceHeading.setFont(new Font("Arial", Font.BOLD, 13));

        JComboBox<String> priceComboBox =
            new JComboBox<>(ticketTypes);

        priceComboBox.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 35)
        );

        // BOOK BUTTON
        JButton bookButton = new JButton("BOOK NOW");
        bookButton.setBackground(blueColor);
        bookButton.setForeground(Color.WHITE);
        bookButton.setFont(new Font("Arial", Font.BOLD, 12));
        bookButton.setFocusPainted(false);
        bookButton.setBorderPainted(false);
        bookButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        bookButton.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 38)
        );

        bookButton.setEnabled(hasShowtimes);

        if (!hasShowtimes) {
            bookButton.setToolTipText(
                "This movie currently has no available showtimes."
            );
        }

        // BOOKING ACTION
        bookButton.addActionListener(e -> {

            // VALIDATE SHOWTIME
            if (showtimeComboBox.getSelectedIndex() == 0) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please select a showtime first.",
                    "Missing Showtime",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            // VALIDATE CINEMA
            if (movie.cinemaNumber != 1 && movie.cinemaNumber != 2) {

                JOptionPane.showMessageDialog(
                    this,
                    "This movie has not been assigned to a valid cinema.",
                    "Invalid Cinema",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            // GET SELECTED TICKET
            String selectedTicket =
                (String) priceComboBox.getSelectedItem();

            if (selectedTicket == null) {
                return;
            }

            String[] ticketParts = selectedTicket.split(" - ");

            String ticketType = ticketParts[0];

            int price = Integer.parseInt(
                ticketParts[1].replace("₱", "")
            );

            // SAVE SELECTED CINEMA AND SHOWTIME
            selectedCinemaNumber = movie.cinemaNumber;

            selectedShowtime =
                showtimeComboBox.getSelectedItem().toString();

            // CLEAR PREVIOUS BOOKING
            OrderData.clearOrders();

            // SAVE BOOKING DETAILS TO ORDERDATA
            OrderData.setBookingDetails(
                movie.cinemaNumber,
                selectedShowtime
            );

            // SAVE SELECTED MOVIE AND TICKET
            OrderData.addMovieTicket(
                movie.title,
                ticketType,
                price
            );

            // OPEN EXISTING MOVIE DETAILS PAGE
            JFrame movieFrame = null;

            switch (index) {

                case 0:
                    movieFrame = new Firstm(this);
                    break;

                case 1:
                    movieFrame = new Secm(this);
                    break;

                case 2:
                    movieFrame = new Thirdm(this);
                    break;

                case 3:
                    movieFrame = new Fourthm(this);
                    break;

                case 4:
                    movieFrame = new Fifthm(this);
                    break;

                default:
                    JOptionPane.showMessageDialog(
                        this,
                        "This movie does not have a booking details page yet.",
                        "Unavailable",
                        JOptionPane.WARNING_MESSAGE
                    );
                    return;
            }

            if (movieFrame != null) {
                movieFrame.setVisible(true);
                setVisible(false);
            }
        });

        // ADD COMPONENTS
        info.add(movieTitle);
        info.add(Box.createVerticalStrut(7));

        info.add(description);
        info.add(Box.createVerticalStrut(12));

        info.add(cinemaLabel);
        info.add(Box.createVerticalStrut(12));

        info.add(showtimeHeading);
        info.add(Box.createVerticalStrut(5));
        info.add(showtimeComboBox);
        info.add(Box.createVerticalStrut(12));

        info.add(priceHeading);
        info.add(Box.createVerticalStrut(7));
        info.add(priceComboBox);
        info.add(Box.createVerticalStrut(15));

        info.add(bookButton);

        card.add(poster, BorderLayout.NORTH);
        card.add(info, BorderLayout.CENTER);

        // HOVER EFFECT
        card.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                Color hoverColor = new Color(40, 48, 70);
                card.setBackground(hoverColor);
                info.setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                card.setBackground(cardColor);
                info.setBackground(cardColor);
            }
        });

        moviePanel.add(card);
    }

    // MAIN METHOD
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new MyFrame();
        });
    }
}
