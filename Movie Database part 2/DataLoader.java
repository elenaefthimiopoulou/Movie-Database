import java.io.*;
import java.util.*;

public class DataLoader {
    // Movies by genre stored here
    Map<String,List<Movie>> moviesByGenre = new HashMap<>();
    // Movies by Average Rating sorted hre
    Map<Integer, List<Movie>> moviesByRating = new TreeMap<>();
    // Movies by reviews count
    Map<Integer, List<Movie>> moviesByReviewsCount = new TreeMap<>();
    // Catalog of all movies
    Set<Movie> moviesCatalog = new HashSet<>();
    // Catalog of all titles
    Set<String> movieTitlesCatalog = new HashSet<>();
    // Catalog of all users
    Set<User> usersCatalog = new HashSet<>();
    // Catalog of all usernames
    Set<String> usernamesCatalog = new HashSet<>();
    // Catalog of users - movies seen
    Map<User, List<Movie>> userListMovies = new HashMap<>();
    // Catalog of all genres
    Set<String> genres = new HashSet<>();
    // Current reading line
    String line;
    // Temporary List of movies
    List<Movie> tempList;

    public Movie getMovieByTitle(String title){
        Movie found = null;
        for(Movie m : moviesCatalog){
            if(m.getTitle().equals(title)){
                found = m;
            }
        }
        return found;
    }

    public User getUserByUsername(String username){
        User found = null;
        for(User u : usersCatalog){
            if(u.getName().equals(username)){
                found = u;
            }
        }
        return found;
    }
    public Movie getMovieByTitleAndYear(String title, int year) {
        for (Movie m : moviesCatalog) {
            if (m.getTitle().equals(title) && m.getYear() == year) {
                return m;
            }
        }
        return null;
    }
    public void loadFromCSV(String filename){
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))){
            reader.readLine(); // Skipping first line

            // Reading a line with like this:
            // movie_title,year,genre,username,rating,comment

            while ((line = reader.readLine()) != null){
                String[] textData = line.split(",");
                    String movieTitle = textData[0];
                    int year = Integer.parseInt(textData[1]);
                    String genre = textData[2];
                    String username = textData[3];
                    int rating = Integer.parseInt(textData[4]);
                    String comment = textData[5];
                    // Every other String after sixth, is just the comment
                    if(textData.length > 6){
                        for(int k = 6; k < textData.length; k++){
                            comment += (textData[k]);
                        }
                    }

                    // Initializing movie
                    Movie movie = getMovieByTitleAndYear(movieTitle, year);
                    if (movie == null) {
                        movie = new Movie( movieTitle, year, genre);
                        moviesCatalog.add(movie);
                    }

                    // Initializing user
                    User user = getUserByUsername(username);
                    if (user == null) {
                        user = new User(username);
                        usersCatalog.add(user);
                    }

                    // Initializing review
                    Review review = new Review(movie, user, rating, comment);
                    movie.addReview(review);
                    movie.addRating(rating);
                    user.addReview(review);


                    // Updating genres
                    genres.add(genre); // Changed

                    // Updating moviesCatalog
                    moviesCatalog.add(movie);

                    // Updating usernamesCatalog
                    usernamesCatalog.add(username);

                    // Updating usersCatalog
                    usersCatalog.add(user);

                    // Updating usersListMovies
                    if (userListMovies.get(user) == null){
                        tempList = new ArrayList<>();
                        tempList.add(movie);
                        userListMovies.put(user, tempList);
                    } else {
                        userListMovies.get(user).add(movie);
                    }

                    // Updating moviesByGenre HashMap
                    if(moviesByGenre.get(genre) == null){
                        tempList = new ArrayList<>();
                        tempList.add(movie);
                        moviesByGenre.put(genre, tempList);
                    }else{
                        if(!moviesByGenre.get(genre).contains(movie)){
                            moviesByGenre.get(genre).add(movie);
                        }
                    }



            }// while

            // Updating moviesByRating (Average Rating) TreeMap
            for(Movie m : moviesCatalog){
                if(moviesByRating.get(m.getAverageRating()) == null){ // If this rating doesn't exist in the keySet
                    tempList = new ArrayList<>();
                    tempList.add(m);
                    moviesByRating.put(m.getAverageRating(), tempList);
                } else {
                    moviesByRating.get(m.getAverageRating()).add(m);
                }
            }

            // Updating moviesByReviewsCount Treemap
            for(Movie m : moviesCatalog){
                if(moviesByReviewsCount.get(m.getReviewCount()) == null){ // If this number doesn't exist in the keySet
                    tempList = new ArrayList<>();
                    tempList.add(m);
                    moviesByReviewsCount.put(m.getReviewCount(), tempList);
                } else {
                    moviesByReviewsCount.get(m.getReviewCount()).add(m);
                }
            }

        }// try
        catch (IOException e){
            System.err.println("Error Reading File...");
        }

    }
    public void printMoviesByGenre(String genre){
        if(genres.contains(genre)){
            System.out.println(moviesByGenre.get(genre));
        } else {
            System.out.println("This genre does not exist");
        }
    }
    public void printMoviesByRating(){
        for(Map.Entry<Integer, List<Movie>> entry : moviesByRating.entrySet()){
            System.out.println("Average Rating: " + entry.getKey() + " - " + entry.getValue());
        }
    }
    public void printMoviesByReviewsCount(){
        for(Map.Entry<Integer, List<Movie>> entry : moviesByReviewsCount.entrySet()){
            System.out.println("Reviews Count: " + entry.getKey() + " - " + entry.getValue());
        }
    }
    public void printTopMoviesByGenre(String genre) {
        if (!moviesByGenre.containsKey(genre)) {
            System.out.println("Genre not found.");
            return;
        }
        List<Movie> tempList = new ArrayList<>(moviesByGenre.get(genre));
        tempList.sort(new Comparator<Movie>() {
            public int compare(Movie m1, Movie m2) {
                return Double.compare(m2.getAverageRating(), m1.getAverageRating());
            }
        });

        System.out.println("Top movies in genre: " + genre);
        for (int i = 0; i < Math.min(5, tempList.size()); i++) {
            Movie m = tempList.get(i);
            System.out.println((i + 1) + ": " + m + " Rating: " + m.getAverageRating());
        }
    }
    public void printAverageRatingByUser(){
        for(User user : usersCatalog){
            System.out.println(user.getName() +"'s Average Rating: " + user.getAverageRating() );
        }
    }
    public void printHighAcceptingMovies(){
        int i = 1;
        System.out.println("High ranking movies:");
        for(Movie m : moviesCatalog){
            int views = 0; // How many people have seen the movie
            int viewsGreaterThanSeven = 0; // viewer's ratings greater than 7
            for(User u : usersCatalog){
                // Checking through the Reviews of User u, if he/she has seen the movie m
                boolean seen = false;
                for(Review r : u.getReviewsList()){
                    if(r.getMovie().equals(m)){
                        views ++;
                        if(r.getRating() > 7){
                            viewsGreaterThanSeven ++;
                        }
                        break;
                    }
                }
            }
            if(viewsGreaterThanSeven >= views*0.8){
                System.out.println(i + ". " + m);
                i++;
            }

        }
    }

}
