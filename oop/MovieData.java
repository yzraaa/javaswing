
import java.util.ArrayList;
import java.util.Arrays;

public class MovieData {

    // AVAILABLE CINEMAS
    public static final int CINEMA_1 = 1;
    public static final int CINEMA_2 = 2;

    // MOVIE CLASS
    public static class Movie {

        public String title;
        public String description;
        public String imagePath;

        public int cinemaNumber;

        public ArrayList<String> showtimes;

        // CONSTRUCTOR
        public Movie(
            String title,
            String description,
            String imagePath,
            int cinemaNumber,
            ArrayList<String> showtimes
        ) {

            this.title = title;
            this.description = description;
            this.imagePath = imagePath;

            this.cinemaNumber = cinemaNumber;
            this.showtimes = new ArrayList<>(showtimes);
        }

        // OLD CONSTRUCTOR FOR COMPATIBILITY
        public Movie(String title, String description, String imagePath) {

            this(
                title,
                description,
                imagePath,
                CINEMA_1,
                new ArrayList<>()
            );
        }
    }

    // MOVIE STORAGE
    public static ArrayList<Movie> movies = new ArrayList<>();

    // DEFAULT MOVIES
    static {

        movies.add(new Movie(
            "eme",
            "Movie description",
            "eme.png",
            CINEMA_1,
            new ArrayList<>(Arrays.asList(
                "10:00 AM",
                "1:00 PM",
                "4:00 PM"
            ))
        ));

        movies.add(new Movie(
            "2 valid id's",
            "Movie description",
            "valid.png",
            CINEMA_2,
            new ArrayList<>(Arrays.asList(
                "11:00 AM",
                "2:00 PM",
                "5:00 PM"
            ))
        ));

        movies.add(new Movie(
            "Spiderman Brand New Day",
            "Movie description",
            "sp.png",
            CINEMA_1,
            new ArrayList<>(Arrays.asList(
                "10:00 AM",
                "1:00 PM",
                "7:00 PM"
            ))
        ));

        movies.add(new Movie(
            "Odyssey",
            "Movie description",
            "ody.png",
            CINEMA_2,
            new ArrayList<>(Arrays.asList(
                "12:00 PM",
                "3:00 PM",
                "6:00 PM"
            ))
        ));

        movies.add(new Movie(
            "digs",
            "Movie description",
            "digs.png",
            CINEMA_1,
            new ArrayList<>(Arrays.asList(
                "9:00 AM",
                "12:00 PM",
                "3:00 PM"
            ))
        ));
    }
}
