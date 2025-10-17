import java.util.*;

public class MovieComparator {

    public static Comparator<Movie> byRating() {
        return new Comparator<Movie>() {
            public int compare(Movie m1, Movie m2) {
                return Double.compare(m2.getAverageRating(), m1.getAverageRating());
            }
        };
    }

    public static Comparator<Movie> byYear() {
        return new Comparator<Movie>() {
            public int compare(Movie m1, Movie m2) {
                return Integer.compare(m1.getYear(), m2.getYear());
            }
        };
    }

    public static Comparator<Movie> byTitle() {
        return new Comparator<Movie>() {
            public int compare(Movie m1, Movie m2) {
                return m1.getTitle().compareToIgnoreCase(m2.getTitle());
            }
        };
    }
}