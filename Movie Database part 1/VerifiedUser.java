import java.util.*;

public class VerifiedUser extends User{
    protected List<Review> verifiedReviews;
    public VerifiedUser(String username){
        super(username);
        this.verifiedReviews = new ArrayList<Review>();

    }

    public List<Review> getReviews(){
        return verifiedReviews;
    }


    public void addReview(Review r) {
        verifiedReviews.add((VerifiedReview) r);
    }

    //polymorphism
    @Override
    public void printDetails(){
        System.out.println("Verified User: " + username);
        System.out.println("Verified Reviews submitted: " + verifiedReviews.size());
    }

    public String toString(){
        return "Verified user: " + username + " (Verified Reviews: " + verifiedReviews.size() + ")";
    }
}
