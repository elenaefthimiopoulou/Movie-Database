public class Review {
    private Movie movie;
    private User user;
    private int rating;
    private String comment;

    public Review(Movie movie, User user, int rating, String comment) {
        this.movie = movie;
        this.user = user;
        this.rating = rating;
        this.comment = comment;
    }

    public int getRating(){
        return rating;
    }
    public Movie getMovie(){return movie;}

}
