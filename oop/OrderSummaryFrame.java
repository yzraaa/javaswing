
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

public class OrderSummaryFrame extends JFrame {

    private JFrame previousPage;
    private ArrayList<String> items;
    private int total;

    private JComboBox<String> paymentBox;

    Color backgroundColor = new Color(15, 18, 30);
    Color cardColor = new Color(28, 33, 50);
    Color blueColor = new Color(40, 100, 230);

    public OrderSummaryFrame(JFrame previousPage) {

        this.previousPage = previousPage;

        refreshOrderData();

        setTitle("WANDI CINEMA - Order Summary");
        setSize(550, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);

        getContentPane().setBackground(backgroundColor);

        // HEADER
        JLabel title = new JLabel("ORDER SUMMARY");
        title.setBounds(40, 20, 470, 50);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        add(title);

        // SELECTED ITEMS
        JLabel itemsLabel = new JLabel("Your Selected Items");
        itemsLabel.setBounds(40, 85, 450, 30);
        itemsLabel.setFont(new Font("Arial", Font.BOLD, 18));
        itemsLabel.setForeground(Color.WHITE);
        add(itemsLabel);

        // ITEMS TEXT AREA
        JTextArea summaryArea = new JTextArea();

        summaryArea.setEditable(false);
        summaryArea.setFont(new Font("Arial", Font.PLAIN, 15));
        summaryArea.setBackground(cardColor);
        summaryArea.setForeground(Color.WHITE);
        summaryArea.setMargin(new Insets(10, 10, 10, 10));
        summaryArea.setLineWrap(true);
        summaryArea.setWrapStyleWord(true);

        if (items.isEmpty()) {
            summaryArea.setText("No items have been ordered.");
        } else {
            for (String item : items) {
                summaryArea.append(item + "\n\n");
            }
        }

        JScrollPane scrollPane = new JScrollPane(summaryArea);
        scrollPane.setBounds(40, 125, 450, 220);
        scrollPane.setBorder(
            new LineBorder(new Color(55, 65, 90), 1)
        );
        add(scrollPane);

        // TOTAL
        JLabel totalLabel = new JLabel(
            "TOTAL: ₱" + total + ".00"
        );

        totalLabel.setBounds(40, 360, 450, 40);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 23));
        totalLabel.setForeground(Color.WHITE);
        add(totalLabel);

        // PAYMENT METHOD
        JLabel paymentLabel = new JLabel("Payment Method:");
        paymentLabel.setBounds(40, 415, 450, 30);
        paymentLabel.setFont(new Font("Arial", Font.BOLD, 16));
        paymentLabel.setForeground(Color.WHITE);
        add(paymentLabel);

        String[] paymentMethods = {
            "Select Payment Method",
            "Cash",
            "GCash",
            "Credit/Debit Card"
        };

        paymentBox = new JComboBox<>(paymentMethods);
        paymentBox.setBounds(40, 450, 450, 35);
        add(paymentBox);

        // PAYMENT INFORMATION
        JLabel paymentInfo = new JLabel(
            "GCash and card payments use demo validation only."
        );

        paymentInfo.setBounds(40, 490, 450, 25);
        paymentInfo.setForeground(Color.LIGHT_GRAY);
        paymentInfo.setFont(new Font("Arial", Font.PLAIN, 11));
        add(paymentInfo);

        // BACK BUTTON
        JButton backButton = new JButton("BACK");

        backButton.setBounds(40, 530, 180, 40);
        backButton.setBackground(cardColor);
        backButton.setForeground(Color.WHITE);
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        add(backButton);
        backButton.addActionListener(e -> goBack());

        // CONFIRM BUTTON
        JButton confirmButton = new JButton("CONFIRM");

        confirmButton.setBounds(260, 530, 230, 40);
        confirmButton.setBackground(blueColor);
        confirmButton.setForeground(Color.WHITE);
        confirmButton.setFont(new Font("Arial", Font.BOLD, 14));
        confirmButton.setFocusPainted(false);
        confirmButton.setBorderPainted(false);
        confirmButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        add(confirmButton);

        confirmButton.addActionListener(e -> processOrder());
    }

    // =========================
    // PROCESS ORDER
    // =========================

    private void processOrder() {

        if (items.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Your order is empty!",
                "Empty Order",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String method = (String) paymentBox.getSelectedItem();

        if (method == null ||
            method.equals("Select Payment Method")) {

            JOptionPane.showMessageDialog(
                this,
                "Please select a payment method!",
                "Payment Required",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // OPEN THE CORRESPONDING PAYMENT FORM
        boolean paymentSuccessful = false;

        switch (method) {

            case "Cash":
                paymentSuccessful = confirmCashPayment();
                break;

            case "GCash":
                paymentSuccessful = processGCashPayment();
                break;

            case "Credit/Debit Card":
                paymentSuccessful = processCardPayment();
                break;
        }

        if (!paymentSuccessful) {
            return;
        }

        // OPEN FINAL RECEIPT
        FinalReceiptFrame receipt = new FinalReceiptFrame(
            this,
            items,
            total,
            method
        );

        receipt.setVisible(true);
        setVisible(false);
    }

    // =========================
    // CASH PAYMENT
    // =========================

    private boolean confirmCashPayment() {

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Payment Method: Cash\n\n"
            + "Total Amount: ₱" + total + ".00\n\n"
            + "Confirm your cash payment?",
            "Cash Payment",
            JOptionPane.YES_NO_OPTION
        );

        return choice == JOptionPane.YES_OPTION;
    }

    // =========================
    // GCASH PAYMENT
    // =========================

    private boolean processGCashPayment() {

        JTextField mobileField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));

        JLabel instruction = new JLabel(
            "<html>Enter your GCash mobile number.<br>"
            + "This is a simulated payment for the project.</html>"
        );

        panel.add(instruction);
        panel.add(new JLabel("GCash Mobile Number:"));
        panel.add(mobileField);

        int result = JOptionPane.showConfirmDialog(
            this,
            panel,
            "GCash Payment",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return false;
        }

        String mobile = mobileField.getText().trim();

        // VALIDATE MOBILE NUMBER
        if (!mobile.matches("09\\d{9}")) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid 11-digit mobile number.\n"
                + "Example: 09123456789",
                "Invalid GCash Number",
                JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        // SIMULATE PAYMENT CONFIRMATION
        int choice = JOptionPane.showConfirmDialog(
            this,
            "GCash Payment Details\n\n"
            + "Mobile Number: " + mobile + "\n"
            + "Amount: ₱" + total + ".00\n\n"
            + "Proceed with simulated payment?",
            "Confirm GCash Payment",
            JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return false;
        }

        JOptionPane.showMessageDialog(
            this,
            "GCash demo payment successful!\n\n"
            + "Amount: ₱" + total + ".00\n"
            + "Mobile Number: " + mobile + "\n\n"
            + "No actual money was transferred.",
            "GCash Payment",
            JOptionPane.INFORMATION_MESSAGE
        );

        return true;
    }

    // =========================
    // CREDIT / DEBIT CARD
    // =========================

    private boolean processCardPayment() {

        JTextField nameField = new JTextField();
        JTextField cardField = new JTextField();
        JTextField expiryField = new JTextField();
        JPasswordField cvvField = new JPasswordField();

        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));

        JLabel instruction = new JLabel(
            "<html>Enter demo card details.<br>"
            + "Do not enter real card information.</html>"
        );

        panel.add(instruction);

        panel.add(new JLabel("Cardholder Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Card Number (16 digits):"));
        panel.add(cardField);

        panel.add(new JLabel("Expiry Date (MM/YY):"));
        panel.add(expiryField);

        panel.add(new JLabel("CVV (3 or 4 digits):"));
        panel.add(cvvField);

        int result = JOptionPane.showConfirmDialog(
            this,
            panel,
            "Credit/Debit Card Payment",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return false;
        }

        String name = nameField.getText().trim();
        String cardNumber = cardField.getText().replaceAll("\\s", "");
        String expiry = expiryField.getText().trim();
        String cvv = new String(cvvField.getPassword()).trim();

        // VALIDATE NAME
        if (name.isEmpty()) {

            showPaymentError("Please enter the cardholder name.");
            return false;
        }

        // VALIDATE CARD NUMBER
        if (!cardNumber.matches("\\d{16}") ||
            !isValidCardNumber(cardNumber)) {

            showPaymentError("Please enter a valid 16-digit card number.");
            return false;
        }

        // VALIDATE EXPIRY
        if (!isValidExpiry(expiry)) {

            showPaymentError(
                "Invalid or expired card date.\n"
                + "Use MM/YY format."
            );

            return false;
        }

        // VALIDATE CVV
        if (!cvv.matches("\\d{3,4}")) {

            showPaymentError(
                "Please enter a valid 3 or 4-digit CVV."
            );

            return false;
        }

        // SHOW CONFIRMATION
        String maskedCard =
            "**** **** **** " + cardNumber.substring(12);

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Card Payment Details\n\n"
            + "Cardholder: " + name + "\n"
            + "Card Number: " + maskedCard + "\n"
            + "Amount: ₱" + total + ".00\n\n"
            + "Proceed with simulated payment?",
            "Confirm Card Payment",
            JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return false;
        }

        JOptionPane.showMessageDialog(
            this,
            "Card demo payment successful!\n\n"
            + "Card: " + maskedCard + "\n"
            + "Amount: ₱" + total + ".00\n\n"
            + "No actual money was transferred.",
            "Card Payment",
            JOptionPane.INFORMATION_MESSAGE
        );

        return true;
    }

    // =========================
    // CARD NUMBER VALIDATION
    // LUHN ALGORITHM
    // =========================

    private boolean isValidCardNumber(String number) {

        int sum = 0;
        boolean doubleDigit = false;

        for (int i = number.length() - 1; i >= 0; i--) {

            int digit = Character.getNumericValue(
                number.charAt(i)
            );

            if (doubleDigit) {

                digit *= 2;

                if (digit > 9) {
                    digit -= 9;
                }
            }

            sum += digit;
            doubleDigit = !doubleDigit;
        }

        return sum % 10 == 0;
    }

    // =========================
    // EXPIRY DATE VALIDATION
    // =========================

    private boolean isValidExpiry(String expiry) {

        if (!expiry.matches("(0[1-9]|1[0-2])/\\d{2}")) {
            return false;
        }

        try {

            DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("MM/yy");

            YearMonth expiryDate =
                YearMonth.parse(expiry, formatter);

            return !expiryDate.isBefore(YearMonth.now());

        } catch (Exception e) {
            return false;
        }
    }

    // =========================
    // PAYMENT ERROR
    // =========================

    private void showPaymentError(String message) {

        JOptionPane.showMessageDialog(
            this,
            message,
            "Payment Validation Error",
            JOptionPane.WARNING_MESSAGE
        );
    }

    // =========================
    // REFRESH ORDER DATA
    // =========================

    private void refreshOrderData() {

        items = OrderData.getItems();
        total = OrderData.getTotal();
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
}
