import java.util.*;

public class Movie {
    private String title;
    private int year;
    private String genre;
    private List<Review> reviews;

    public Movie(String title, int year, String genre) {
        this.title = title;
        this.year = year;
        this.genre = genre;
        this.reviews = new ArrayList<>();
    }

    public void addReview(Review review){
        reviews.add(review);
    }

    public String getTitle() {
        return title;
    }
    public String getGenre(){return genre;}
    public int getYear(){return year;}

    // Number of Reviews
    public int getReviewCount(){
        return reviews.size(); // Reviews of each movie are equal with its comments
    }

    // Information about rating of each movie
    private int ratingsCount = 0;
    private int ratingsSum = 0;

    public void addRating(int rating){

        ratingsCount ++;
        ratingsSum += rating;
    }
    // Average Rating
    public int getAverageRating(){
        if (ratingsCount != 0){
            return ratingsSum/ratingsCount; // Returns the value without the numbers of the decimal point
        }
        return 0;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Movie)) return false;
        Movie other = (Movie) obj;
        // Movies are equal if they have the same title and year
        return title.equals(other.title) && year == other.year;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, year);
    }

    @Override
    public String toString(){
        return title + ": " + genre + " (" + year + ")";
    }

}
