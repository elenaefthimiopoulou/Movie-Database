import java.util.*;

public class User implements Printable {
    protected String username;
    protected List<Review> reviews;

    public User(String username) {
        this.username = username;
        this.reviews = new ArrayList<>();
        Catalog.addUser(this);
    }

    public void addReview(Review r) {
        reviews.add(r);
    }

    public String getUsername() {
        return username;
    }

    public List<Review> getReviews(){
        return reviews;
    }


    public void printDetails() {
        System.out.println("User: " + username);
        System.out.println("Reviews submitted: " + reviews.size());
    }
    public String toString(){
        return "User: " + username + " (Reviews: " + reviews.size() + ")";
    }
} 