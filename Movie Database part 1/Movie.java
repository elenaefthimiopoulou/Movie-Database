import java.util.*;

public class Movie implements Printable {
    private String title;
    private int year;
    private List<String> genres;
    private String director;
    private List<Review> reviews;
    private Map<String,List<Movie>> relatedMovies;

    public Movie(String title, int year, List<String> genres, String director) {
        this.title = title;
        this.year = year;
        this.genres = new ArrayList<>(genres);
        this.director = director;
        this.reviews = new ArrayList<Review>();
        this.relatedMovies = new HashMap<String,List<Movie> >();
        Catalog.addMovie(this); // Adds the new movie into the Movie Catalog

    }

    public void addReview(Review r) {
        reviews.add(r);
    }
    public List<Review> getReviews(){return reviews;}

    public void setRelatedMovies(String g, List<Movie> m){
        relatedMovies.put(g, m);
    }

    public Map<String,List<Movie>> getRelatedMovies(){
        Catalog.addRelated(this); // Add the Related Movies of the movie created
        return relatedMovies;}

    public String getDirector(){return director;}


    public List<String> getGenresList(){return genres;}


    public double getAverageRating() {
        if (reviews.isEmpty()) return 0;
        double total = 0;
        for (Review r : reviews) {
            total += r.getWeightedRating();
        }
        return total / reviews.size();
    }


    public void printDetails() {
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
        System.out.println("Genres: " + genres);
        System.out.println("Director: " + director);
        System.out.println("Average Rating: " + getAverageRating());
    }

    public String getTitle(){return title;}
    public int getYear(){return year;}

    public String toString(){
        return title + " (" + year + ") - Rating: " + getAverageRating();
    }
}