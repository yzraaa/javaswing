import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FinalReceiptFrame extends JFrame {

    private JFrame previousPage;

    private Color bg = new Color(15, 18, 30);
    private Color card = new Color(28, 33, 50);
    private Color blue = new Color(40, 100, 230);

    public FinalReceiptFrame(
        JFrame previousPage,
        ArrayList<String> items,
        int total,
        String payment
    ) {

        this.previousPage = previousPage;

        setTitle("WANDI CINEMA - Final Receipt");
        setSize(700, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        getContentPane().setBackground(bg);

        // MAIN PANEL
        JPanel main = new JPanel(new BorderLayout(0, 20));
        main.setBackground(bg);
        main.setBorder(new EmptyBorder(25, 40, 25, 40));

        // =========================
        // HEADER
        // =========================

        JLabel title = new JLabel("WANDI CINEMA");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitle = new JLabel("OFFICIAL BOOKING RECEIPT");
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setFont(new Font("Arial", Font.BOLD, 15));
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 5));
        heading.setBackground(bg);
        heading.add(title);
        heading.add(subtitle);

        main.add(heading, BorderLayout.NORTH);

        // =========================
        // RECEIPT CONTENT
        // =========================

        JTextArea receipt = new JTextArea();

        receipt.setEditable(false);
        receipt.setFont(new Font("Monospaced", Font.PLAIN, 14));
        receipt.setBackground(Color.WHITE);
        receipt.setForeground(Color.BLACK);
        receipt.setBorder(new EmptyBorder(20, 20, 20, 20));
        receipt.setLineWrap(true);
        receipt.setWrapStyleWord(true);

        String date = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("MMMM dd, yyyy | hh:mm a")
        );

        String receiptNumber = "WANDI-" + System.currentTimeMillis();

        receipt.append("================================================\n");
        receipt.append("                 WANDI CINEMA\n");
        receipt.append("              OFFICIAL RECEIPT\n");
        receipt.append("================================================\n\n");

        receipt.append("RECEIPT NO.: " + receiptNumber + "\n");
        receipt.append("DATE: " + date + "\n");

        receipt.append("\n------------------------------------------------\n");
        receipt.append("BOOKING INFORMATION\n");
        receipt.append("------------------------------------------------\n");

        receipt.append(
            "MOVIE: " + safeValue(OrderData.getMovieName()) + "\n"
        );

        receipt.append(
            "CINEMA: " + getCinemaDetails() + "\n"
        );

        receipt.append(
            "SHOWTIME: " + safeValue(OrderData.getShowtime()) + "\n"
        );

        receipt.append(
            "TICKETS: " + OrderData.getTicketQuantity() + "\n"
        );

        receipt.append("\n------------------------------------------------\n");
        receipt.append("ORDER DETAILS\n");
        receipt.append("------------------------------------------------\n");

        if (items != null && !items.isEmpty()) {

            for (String item : items) {
                receipt.append(item + "\n\n");
            }

        } else {
            receipt.append("No order details available.\n");
        }

        receipt.append("------------------------------------------------\n");
        receipt.append("TOTAL AMOUNT:       PHP " + total + ".00\n");
        receipt.append("PAYMENT METHOD:     " + payment + "\n");

        receipt.append("PAYMENT STATUS:     DEMO PAYMENT SUCCESSFUL\n");

        receipt.append("================================================\n\n");
        receipt.append("             THANK YOU FOR BOOKING!\n");
        receipt.append("               ENJOY YOUR MOVIE!\n\n");
        receipt.append("       PLEASE PRESENT THIS RECEIPT AT THE CINEMA.\n");
        receipt.append("================================================\n");

        // =========================
        // SAVE FINAL RECEIPT TO DATABASE
        // =========================

        DatabaseHelper.saveReceipt(
            receiptNumber,
            OrderData.getMovieName(),
            OrderData.getCinemaNumber(),
            OrderData.getShowtime(),
            OrderData.getTicketType(),
            OrderData.getTicketPrice(),
            OrderData.getTicketQuantity(),
            total,
            payment,
            receipt.getText()
        );

        JScrollPane scrollPane = new JScrollPane(receipt);
        scrollPane.setBorder(
            new LineBorder(new Color(55, 65, 90), 1)
        );

        main.add(scrollPane, BorderLayout.CENTER);

        // =========================
        // PAYMENT STATUS
        // =========================

        JPanel statusPanel = new JPanel();
        statusPanel.setBackground(card);
        statusPanel.setBorder(
            new EmptyBorder(12, 10, 12, 10)
        );

        JLabel statusLabel = new JLabel(
            "✓  BOOKING CONFIRMED"
        );

        statusLabel.setForeground(new Color(100, 220, 140));
        statusLabel.setFont(new Font("Arial", Font.BOLD, 16));

        statusPanel.add(statusLabel);

        // =========================
        // FINISH BUTTON
        // =========================

        JButton finish = new JButton("FINISH BOOKING");

        finish.setBackground(blue);
        finish.setForeground(Color.WHITE);
        finish.setFont(new Font("Arial", Font.BOLD, 15));
        finish.setFocusPainted(false);
        finish.setBorderPainted(false);
        finish.setCursor(new Cursor(Cursor.HAND_CURSOR));
        finish.setPreferredSize(new Dimension(200, 42));

        finish.addActionListener(e -> finishBooking());

        JPanel bottom = new JPanel(new BorderLayout(0, 12));
        bottom.setBackground(bg);

        bottom.add(statusPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(bg);
        buttonPanel.add(finish);

        bottom.add(buttonPanel, BorderLayout.SOUTH);

        main.add(bottom, BorderLayout.SOUTH);

        add(main);
    }

    // =========================
    // CINEMA DETAILS
    // =========================

    private String getCinemaDetails() {

        int cinema = OrderData.getCinemaNumber();

        if (cinema == 1 || cinema == 2) {
            return "Cinema " + cinema;
        }

        return "Not available";
    }

    // =========================
    // SAFE TEXT
    // =========================

    private String safeValue(String value) {

        if (value == null || value.trim().isEmpty()) {
            return "Not available";
        }

        return value;
    }

    // =========================
    // FINISH BOOKING
    // =========================

    private void finishBooking() {

        // CLEAR ORDER DATA
        OrderData.clearOrders();

        // RETURN TO HOMEPAGE
        if (previousPage != null) {
            previousPage.dispose();
        }

        new MyFrame();

        dispose();
    }
}
