
import java.util.ArrayList;

public class OrderData {

    public static ArrayList<String> items = new ArrayList<>();
    public static int total = 0;

    // MOVIE TICKET INFORMATION
    private static String movieName;
    private static String ticketType;
    private static int ticketPrice;
    private static int ticketQuantity = 0;
    private static String movieTicketOrder;

    // CINEMA BOOKING INFORMATION
    private static int cinemaNumber;
    private static String showtime;

    // SAVE CINEMA AND SHOWTIME
    public static void setBookingDetails(
        int cinema,
        String time
    ) {
        cinemaNumber = cinema;
        showtime = time;
    }

    // ADD MOVIE TICKET
    public static void addMovieTicket(
        String movie,
        String type,
        int price
    ) {

        removePreviousMovieTicket();

        movieName = movie;
        ticketType = type;
        ticketPrice = price;
        ticketQuantity = 1;

        updateMovieTicket();
    }

    // UPDATE TICKET QUANTITY BASED ON SELECTED SEATS
    public static void setMovieTicketQuantity(int quantity) {

        if (movieName == null || quantity < 1) {
            return;
        }

        removePreviousMovieTicket();

        ticketQuantity = quantity;

        updateMovieTicket();
    }

    // REMOVE PREVIOUS MOVIE TICKET ENTRY
    private static void removePreviousMovieTicket() {

        if (movieTicketOrder != null) {
            items.remove(movieTicketOrder);
            total -= ticketPrice * ticketQuantity;
            movieTicketOrder = null;
        }
    }

    // CREATE MOVIE TICKET ENTRY
    private static void updateMovieTicket() {

        if (movieName == null) {
            return;
        }

        movieTicketOrder = "MOVIE TICKET: " + movieName
            + " - " + ticketType
            + " x" + ticketQuantity
            + " - Cinema " + cinemaNumber
            + " - " + showtime
            + " - ₱" + (ticketPrice * ticketQuantity) + ".00";

        items.add(movieTicketOrder);

        total += ticketPrice * ticketQuantity;
    }

    // ADD FOOD
    public static void addFood(String foodName, int price) {

        String order = "FOOD: " + foodName
            + " - ₱" + price + ".00";

        items.add(order);
        total += price;
    }

    // ADD OTHER ORDERS
    public static void addOrder(
        String name,
        String type,
        int price
    ) {

        String order = name + " - " + type
            + " - ₱" + price + ".00";

        items.add(order);
        total += price;
    }

    // GET TOTAL
    public static int getTotal() {
        return total;
    }

    // GET ALL ITEMS
    public static ArrayList<String> getItems() {
        return new ArrayList<>(items);
    }

    // GET MOVIE NAME
    public static String getMovieName() {
        return movieName;
    }

    // GET CINEMA NUMBER
    public static int getCinemaNumber() {
        return cinemaNumber;
    }

    // GET SHOWTIME
    public static String getShowtime() {
        return showtime;
    }

    // GET TICKET QUANTITY
    public static int getTicketQuantity() {
        return ticketQuantity;
    }

    // CLEAR ORDERS
    public static void clearOrders() {

        items.clear();
        total = 0;

        movieName = null;
        ticketType = null;
        ticketPrice = 0;
        ticketQuantity = 0;
        movieTicketOrder = null;

        cinemaNumber = 0;
        showtime = null;
    }
}
