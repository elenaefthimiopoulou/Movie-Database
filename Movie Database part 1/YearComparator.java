import java.util.*;

public class YearComparator implements Comparator<Movie> {
    public int compare(Movie m1, Movie m2) {
        return Integer.compare(m2.getYear(), m1.getYear());
    }
}