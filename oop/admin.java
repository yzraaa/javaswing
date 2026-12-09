
import javax.swing.*;
import java.awt.*;

public class admin extends JFrame {

    private JFrame previousPage;

    // Constructor for opening admin without a previous frame
    public admin() {
        this(null);
    }

    // Constructor for opening admin from MyFrame
    public admin(JFrame previousPage) {

        this.previousPage = previousPage;

        setTitle("WANDI CINEMA - Admin Login");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);

        // Background
        JPanel background = new JPanel();
        background.setBounds(0, 0, 500, 450);
        background.setBackground(new Color(20, 25, 45));
        background.setLayout(null);

        // Title
        JLabel title = new JLabel("WANDI CINEMA");
        title.setBounds(100, 35, 300, 45);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitle = new JLabel("ADMIN LOGIN");
        subtitle.setBounds(100, 85, 300, 25);
        subtitle.setFont(new Font("Arial", Font.BOLD, 16));
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);

        // Username
        JLabel userLabel = new JLabel("Username");
        userLabel.setBounds(100, 140, 300, 25);
        userLabel.setForeground(Color.WHITE);
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JTextField USER = new JTextField();
        USER.setBounds(100, 165, 300, 35);
        USER.setFont(new Font("Arial", Font.PLAIN, 15));

        // Password
        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(100, 210, 300, 25);
        passLabel.setForeground(Color.WHITE);
        passLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JPasswordField PASS = new JPasswordField();
        PASS.setBounds(100, 235, 300, 35);
        PASS.setFont(new Font("Arial", Font.PLAIN, 15));

        // Login Button
        JButton loginButton = new JButton("LOGIN");
        loginButton.setBounds(100, 290, 300, 40);
        loginButton.setBackground(new Color(55, 100, 220));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 15));
        loginButton.setFocusPainted(false);

        // Sign Up Button
        JButton signupButton = new JButton("SIGN UP");
        signupButton.setBounds(100, 340, 140, 35);
        signupButton.setBackground(new Color(50, 55, 75));
        signupButton.setForeground(Color.WHITE);
        signupButton.setFocusPainted(false);

        // Back Button
        JButton backButton = new JButton("BACK");
        backButton.setBounds(260, 340, 140, 35);
        backButton.setBackground(new Color(50, 55, 75));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);

        // Login Validation
        loginButton.addActionListener(e -> {

            String username = USER.getText();
            String password = new String(PASS.getPassword());

            if (username.equals("admin") && password.equals("1234")) {

                JOptionPane.showMessageDialog(
                    this,
                    "Login Successful!"
                );

                // Open Admin Dashboard
                new AdminDashboardFrame(this);

                // Hide login frame
                setVisible(false);

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Invalid Username or Password!",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // Sign Up Action
        signupButton.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                this,
                "Sign Up Page will open here."
            );

        });

        // Back Action
        backButton.addActionListener(e -> goBack());

        // Add components
        background.add(title);
        background.add(subtitle);
        background.add(userLabel);
        background.add(USER);
        background.add(passLabel);
        background.add(PASS);
        background.add(loginButton);
        background.add(signupButton);
        background.add(backButton);

        add(background);

        setVisible(true);
    }

    // Back to Previous Frame
    private void goBack() {

        if (previousPage != null) {

            previousPage.setVisible(true);

        } else {

            new MyFrame().setVisible(true);

        }

        dispose();
    }

    // Return to Main Screen after Logout
    public void logoutToMain() {

        goBack();
    }
}
