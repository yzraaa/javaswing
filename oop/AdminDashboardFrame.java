
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class AdminDashboardFrame extends JFrame {

    private JFrame previousPage;

    Color backgroundColor = new Color(15, 18, 30);
    Color sidebarColor = new Color(20, 25, 45);
    Color cardColor = new Color(28, 33, 50);
    Color blueColor = new Color(40, 100, 230);

    private JLabel movieCountLabel;

    public AdminDashboardFrame(JFrame previousPage) {

        this.previousPage = previousPage;

        setTitle("WANDI CINEMA - Admin Dashboard");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        // SIDEBAR

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(250, 750));
        sidebar.setBackground(sidebarColor);
        sidebar.setLayout(null);

        JLabel logo = new JLabel("WANDI CINEMA");
        logo.setBounds(20, 35, 210, 40);
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 22));
        logo.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel adminLabel = new JLabel("ADMIN PANEL");
        adminLabel.setBounds(20, 80, 210, 25);
        adminLabel.setForeground(Color.LIGHT_GRAY);
        adminLabel.setFont(new Font("Arial", Font.BOLD, 13));
        adminLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JButton dashboardButton = createSidebarButton("DASHBOARD");
        dashboardButton.setBounds(20, 150, 210, 45);

        JButton moviesButton = createSidebarButton("MANAGE MOVIES");
        moviesButton.setBounds(20, 210, 210, 45);

        JButton logoutButton = createSidebarButton("LOGOUT");
        logoutButton.setBounds(20, 630, 210, 45);

        sidebar.add(logo);
        sidebar.add(adminLabel);
        sidebar.add(dashboardButton);
        sidebar.add(moviesButton);
        sidebar.add(logoutButton);

        // MAIN CONTENT

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(backgroundColor);
        mainPanel.setLayout(null);

        JLabel welcomeLabel = new JLabel("Welcome, Administrator!");
        welcomeLabel.setBounds(40, 30, 600, 45);
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 28));

        JLabel subtitle = new JLabel(
            "Manage your WANDI CINEMA application here."
        );
        subtitle.setBounds(40, 80, 650, 25);
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));

        // MOVIE COUNT CARD

        JPanel movieCard = createCard(
            "TOTAL MOVIES",
            "Movies currently registered in the system."
        );

        movieCard.setBounds(40, 160, 320, 180);

        movieCountLabel = new JLabel(
            String.valueOf(MovieData.movies.size())
        );

        movieCountLabel.setBounds(20, 105, 280, 45);
        movieCountLabel.setForeground(new Color(80, 150, 255));
        movieCountLabel.setFont(new Font("Arial", Font.BOLD, 32));

        movieCard.add(movieCountLabel);

        // MOVIE MANAGEMENT CARD

        JPanel infoCard = createCard(
            "MOVIE MANAGEMENT",
            "Add, edit, change posters, and delete movies."
        );

        infoCard.setBounds(390, 160, 320, 180);

        // MANAGE MOVIES BUTTON

        JButton manageButton = new JButton("MANAGE MOVIES");
        manageButton.setBounds(40, 370, 250, 45);
        styleButton(manageButton);

        mainPanel.add(welcomeLabel);
        mainPanel.add(subtitle);
        mainPanel.add(movieCard);
        mainPanel.add(infoCard);
        mainPanel.add(manageButton);

        // BUTTON ACTIONS

        dashboardButton.addActionListener(e -> {

            updateMovieCount();

            JOptionPane.showMessageDialog(
                this,
                "Dashboard updated successfully!"
            );
        });

        moviesButton.addActionListener(e -> openMovieManagement());

        manageButton.addActionListener(e -> openMovieManagement());

        logoutButton.addActionListener(e -> logout());

        // WINDOW CLOSING

        addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {
                returnToLogin();
            }
        });

        // ADD PANELS

        add(sidebar, BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // OPEN MOVIE MANAGEMENT

    private void openMovieManagement() {

        new MovieManagementFrame(this);

        setVisible(false);
    }

    // UPDATE MOVIE COUNT

    public void updateMovieCount() {

        movieCountLabel.setText(
            String.valueOf(MovieData.movies.size())
        );
    }

    // SIDEBAR BUTTON DESIGN

    private JButton createSidebarButton(String text) {

        JButton button = new JButton(text);

        button.setBackground(cardColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // DASHBOARD CARD DESIGN

    private JPanel createCard(String title, String description) {

        JPanel card = new JPanel();
        card.setBackground(cardColor);
        card.setLayout(null);

        card.setBorder(
            new LineBorder(new Color(55, 65, 90), 1)
        );

        JLabel cardTitle = new JLabel(title);
        cardTitle.setBounds(20, 20, 280, 30);
        cardTitle.setForeground(Color.WHITE);
        cardTitle.setFont(new Font("Arial", Font.BOLD, 17));

        JLabel cardDescription = new JLabel(
            "<html>" + description + "</html>"
        );

        cardDescription.setBounds(20, 60, 280, 45);
        cardDescription.setForeground(Color.LIGHT_GRAY);
        cardDescription.setFont(new Font("Arial", Font.PLAIN, 13));

        card.add(cardTitle);
        card.add(cardDescription);

        return card;
    }

    // BUTTON STYLE

    private void styleButton(JButton button) {

        button.setBackground(blueColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // RETURN TO LOGIN

    private void returnToLogin() {

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Return to the admin login page?",
            "Return",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            if (previousPage != null) {
                previousPage.setVisible(true);
            }

            dispose();
        }
    }

    // LOGOUT

    private void logout() {

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to logout?",
            "Logout",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            if (previousPage instanceof admin) {

                ((admin) previousPage).logoutToMain();

            } else if (previousPage != null) {

                previousPage.setVisible(true);
            }

            dispose();
        }
    }
}
 