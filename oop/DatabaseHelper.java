import java.sql.*;

/**
 * Saves the FINAL RECEIPT of a booking to MySQL.
 *
 * Requires the MySQL Connector/J jar (mysql-connector-j-x.x.x.jar) on the
 * classpath and a running MySQL server (e.g. XAMPP).
 *
 * Change USER and PASSWORD below to match your MySQL setup.
 * XAMPP default: user "root", empty password.
 */
public class DatabaseHelper {

    private static final String HOST = "localhost";
    private static final int PORT = 3306;
    private static final String DB_NAME = "wandi_cinema";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private static final String SERVER_URL =
        "jdbc:mysql://" + HOST + ":" + PORT + "/?useSSL=false&allowPublicKeyRetrieval=true";

    private static final String DB_URL =
        "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB_NAME
        + "?useSSL=false&allowPublicKeyRetrieval=true";

    // Create the database and table if they do not exist yet
    static {
        try (Connection conn = DriverManager.getConnection(SERVER_URL, USER, PASSWORD);
             Statement st = conn.createStatement()) {

            st.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             Statement st = conn.createStatement()) {

            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS final_receipts (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "receipt_number VARCHAR(50) NOT NULL, " +
                "movie_title VARCHAR(255), " +
                "cinema_number INT, " +
                "showtime VARCHAR(50), " +
                "ticket_type VARCHAR(50), " +
                "ticket_price INT, " +
                "ticket_quantity INT, " +
                "total_amount INT NOT NULL, " +
                "payment_method VARCHAR(50), " +
                "receipt_text TEXT, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)"
            );

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Saves one final receipt. Returns the new row id, or -1 if saving failed.
     */
    public static int saveReceipt(String receiptNumber, String movieTitle,
                                  int cinemaNumber, String showtime,
                                  String ticketType, int ticketPrice,
                                  int ticketQuantity, int totalAmount,
                                  String paymentMethod, String receiptText) {

        String sql = "INSERT INTO final_receipts " +
                     "(receipt_number, movie_title, cinema_number, showtime, " +
                     "ticket_type, ticket_price, ticket_quantity, total_amount, " +
                     "payment_method, receipt_text) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement ps = conn.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, receiptNumber);
            ps.setString(2, movieTitle);
            ps.setInt(3, cinemaNumber);
            ps.setString(4, showtime);
            ps.setString(5, ticketType);
            ps.setInt(6, ticketPrice);
            ps.setInt(7, ticketQuantity);
            ps.setInt(8, totalAmount);
            ps.setString(9, paymentMethod);
            ps.setString(10, receiptText);
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }
} 
