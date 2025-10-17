import java.util.*;

public class Catalog {
    private static List<Movie> moviesCatalog = new ArrayList<>();

    private static List<User> usersCatalog = new ArrayList<>();
    private static List<Review> reviewsCatalog = new ArrayList<>();
    private static Set<String> genresCatalog = new HashSet<>(); //keys: Movies | values: Genres

    private static List<String> userUsernames = new ArrayList<>();

    private static List<String> movieTitles = new ArrayList<>();
    private static Set<String> directorsCatalog = new HashSet<>();

    public static void addMovie(Movie m) {
        moviesCatalog.add(m);
        movieTitles.add(m.getTitle());
        directorsCatalog.add(m.getDirector());
        genresCatalog.addAll(m.getGenresList()); //Changed this - it was in a method bellow

    }

    public static void addUser(User u){
        usersCatalog.add(u);
        userUsernames.add(u.getUsername());
    }

    public static void addReview(Review r){
        reviewsCatalog.add(r);
    }
    public static User getUser(String username){
        User foundUser = null;
        for(User u : usersCatalog){
            if(username.equals(u.getUsername())){
                foundUser = u;
                break;
            }
        }
        return foundUser;
    }
    public static Set<String> getDirectorsCatalog(){return directorsCatalog;}

    public static double getDirectorAverageRating(String d){
        int total = 0;
        double sum = 0;
        for(Movie m : moviesCatalog){
            if(m.getDirector().equalsIgnoreCase(d)){
                total ++;
                sum += m.getAverageRating();
            }
        }
        return sum/total;
    }

    // Search by title
    public static Movie getMovieByTitle(String title){
        Movie foundMovie = null;
        for(Movie m : moviesCatalog){
            if(title.equalsIgnoreCase(m.getTitle())){
                foundMovie = m;
            }
        }
        return foundMovie;
    }

    // Search by genre
    public static List<Movie> getMovieByGenre(String genre){
        List<Movie> foundMovies = new ArrayList<>();
        for(Movie m : moviesCatalog){
            if(m.getGenresList().contains(genre)){
                foundMovies.add(m);
            }
        }
        return foundMovies;
    }

    //Search by Average Rating
    public static List<Movie> getMovieByRating(Double rating){
        List<Movie> foundMovies = new ArrayList<>();
        for(Movie m: moviesCatalog){
            if(m.getAverageRating() == rating){
                foundMovies.add(m);
            }
        }
        return foundMovies;
    }
    //Search by Director
    public static List<Movie> getMovieByDirector(String director){
        List<Movie> foundMovies = new ArrayList<>();
        for(Movie m: moviesCatalog){
            if(m.getDirector().equalsIgnoreCase(director)){
                foundMovies.add(m);
            }
        }
        return foundMovies;
    }
    public static void addRelated(Movie m){
        List<Movie> relatedMovieTempList;
        // Search all movies and find these related by Genre
        for(String genre : genresCatalog){
            if(m.getGenresList().contains(genre)){
                relatedMovieTempList = new ArrayList<>();
                for(Movie movie : moviesCatalog){
                    if(movie.getGenresList().contains(genre) && !movie.equals(m)){
                        relatedMovieTempList.add(movie);
                    }
                }
                m.setRelatedMovies("Genre", relatedMovieTempList);
            }
        }
        relatedMovieTempList = new ArrayList<>();
        // Search all movies and find these related by Director
        for(Movie movie : moviesCatalog){
            if(m.getDirector().equals(movie.getDirector()) && !movie.equals(m)){
                relatedMovieTempList.add(movie);
            }
            m.setRelatedMovies("Director", relatedMovieTempList);
        }
    }


    public static List<User> getUsersCatalog(){return usersCatalog;}


    public static List<String> getUserUsernames() {
        return userUsernames;
    }
    public static List<String> getMovieTitles(){
        return movieTitles;
    }

    public static List<Movie> getMoviesCatalog() {
        return moviesCatalog;
    }


    public static Set<String> getGenresCatalog() {
        return genresCatalog;
    }

    /**
    //Best movie for each genre
    private static Map<String, List<String>> bestMovieGenre = new HashMap<>();

    public static Map<String, List<String>> bestMovieGenre() {
        for (String g : Catalog.genresCatalog) {
            double maxRating = 0;
            List<String> tempList = new ArrayList<>();
            for (Movie m : Catalog.moviesCatalog) {
                if (m.getGenresList().contains(g)) {
                    if (m.getAverageRating() > maxRating) {
                        maxRating = m.getAverageRating();
                        tempList.clear();
                        tempList.add(m.getTitle());
                    } else if (m.getAverageRating() == maxRating) {
                        tempList.add(m.getTitle());

                    }
                }
            }
            bestMovieGenre.put(g, tempList);
        }
        return bestMovieGenre;
    }
     **/

    public static void printMovies() {
        for (Movie m : moviesCatalog) {
            m.printDetails();
            System.out.println(" ");

        }
    }
    public static void printUsers(){
        for(User u : usersCatalog){
            u.printDetails();
            System.out.println(" ");
        }
    }
    public static void printReviews(){
        for(Review r : reviewsCatalog){
            r.printDetails();
            System.out.println(" ");

        }
    }
}