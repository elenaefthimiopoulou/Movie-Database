import java.util.*;

public class Recommender {

    // Data from DataLoader
    private Map<User, List<Movie>> userListMovies;
    private Map<String, List<Movie>> moviesByGenre;

    List<Movie> tempList;

    // Loaded from this constructor
    public Recommender(Map<User, List<Movie>> userListMovies, Map<String, List<Movie>> moviesByGenre) {
        this.userListMovies = userListMovies;
        this.moviesByGenre = moviesByGenre;
    }

    // Collaborative filtering
    public List<Movie> recommendByUserSimilarity(User user) {

        // All similar users (of given user), and their mse
        Map<User, Double> similarUsers = new HashMap<>();


        for (User u : userListMovies.keySet()) {
            if (u.equals(user)) continue; // We skip the given user

            // A set of all common movies between the users calculated by their mse
            Set<Movie> commonMovies = new HashSet<>(user.getMovies());
            commonMovies.retainAll(userListMovies.get(u));

            if (commonMovies.isEmpty()) continue;

            double sum = 0;
            int count = 0;

            // Calculating mse
            for (Movie m : commonMovies) {
                sum += Math.pow(user.getRatingForMovie(m) - u.getRatingForMovie(m), 2);
                count++;
            }
            double mse = sum / count;
            if (mse < 4) {
                similarUsers.put(u, mse);
            }

        }

        // A set of recommended movies
        Set<Movie> recommendations = new HashSet<>();
        for (User u : similarUsers.keySet()) {
            for(Movie m : userListMovies.get(u)){
                if(!user.getMovies().contains(m) && u.getRatingForMovie(m) > 7){
                    recommendations.add(m);
                }
            }
        }

        return new ArrayList<>(recommendations);
    }

    // Content-Based Filtering
    public List<Movie> recommendByContent(User user){

        // Map of Genre and movies seen by the user
        Map<String, List<Movie>> genresAndMovies = new HashMap<>();

        for(Movie m : user.getMovies()){
            if(!genresAndMovies.containsKey(m.getGenre())){
                tempList = new ArrayList<>();
                tempList.add(m);
                genresAndMovies.put(m.getGenre(), tempList);
            } else{
                genresAndMovies.get(m.getGenre()).add(m);
            }
        }
        // Calculating average rating for each genre seen by the given user
        Map<String, Double> ratingByGenres = new HashMap<>();

        for(String genre : genresAndMovies.keySet()){
            int sum = 0;
            for(Movie m : genresAndMovies.get(genre)){
                sum += user.getRatingForMovie(m); // We want the rating of the given user
            }
            ratingByGenres.put(genre,(double) sum / genresAndMovies.get(genre).size());
        }

        // List with the Content-Based Filtered movies
        List<Movie> contentBased = new ArrayList<>();
        // For each genre in the catalog
        for(String genre : ratingByGenres.keySet()){
            // if this genre is accepted by Content-Based Filtering
            if(ratingByGenres.get(genre) > 7){
                for(Movie m : moviesByGenre.get(genre)){
                    // We check the movies which user hasn't seen
                    if(!user.getMovies().contains(m)){
                        // And we add them to the list
                        contentBased.add(m);
                    }
                }
            }
        }
        return contentBased;
    }
}
