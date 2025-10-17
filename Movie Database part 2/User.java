import java.util.*;

public class User {
    private String name;
    private List<Review> reviewsList;

    public User(String name) {
        this.name = name;
        this.reviewsList = new ArrayList<>();
    }
    public int getAverageRating(){
        int sum = 0;
        for(Review r: reviewsList){
            sum += r.getRating();
        }
        if (!reviewsList.isEmpty()){
            return sum/reviewsList.size();
        }
        return 0;
    }
    public List<Review> getReviewsList(){return reviewsList;}

    public List<Movie> getMovies(){
        List<Movie> tempList = new ArrayList<>();
        for(Review r : reviewsList){
            tempList.add(r.getMovie());
        }
        return tempList;
    }

    public int  getRatingForMovie(Movie m){
        for(Review r :reviewsList){
            if (r.getMovie().equals(m)){return r.getRating();}
        }
        return 0;
    }

    public void addReview(Review r){
        reviewsList.add(r);
    }


    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof User)) return false;
        User other = (User) obj;
        return this.name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
