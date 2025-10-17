public abstract class Review implements Printable {
    protected User user;
    protected double rating;
    protected String comment;
    protected Movie movie;

    public Review(User user, double rating, String comment, Movie movie) {
        this.user = user;
        this.rating = rating;
        this.comment = comment;
        this.movie = movie;
        Catalog.addReview(this);
    }

    public abstract double getWeightedRating();

    public String getComment(){
        return comment;
    }

    public User getUser(){
        return user;
    }

    public void printDetails() {
        System.out.println(user.getUsername() + " rated " + movie.getTitle() + " with: " + rating + "/10");
        if (comment != null && !comment.isEmpty())
            System.out.println("Comment: " + comment);
    }

    public String toString(){
        return user.getUsername() + " rated " + movie.getTitle() + " with: " + rating + "/10";
    }
}

