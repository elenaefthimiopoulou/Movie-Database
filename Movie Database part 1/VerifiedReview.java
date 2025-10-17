public class VerifiedReview extends Review{

    public VerifiedReview(User user, double rating, String comment, Movie movie) {
        super(user, rating, comment, movie);
    }


    public double getWeightedRating() {
        return Math.min(Math.round(rating * 1.2), 10);
    } //Verified Review has bonus points


}
