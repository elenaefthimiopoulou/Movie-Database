import java.util.*;

//ELENI EFTHYMIOPOULOU - 3240052 - p3240052@aueb.gr
//GEORGOS GIANNOPOULOS - 3240024 - p3240024@aueb.gr

public class Main {
    public static void main(String[] args){

        DataLoader dl = new DataLoader();


        dl.loadFromCSV("reviews.csv");
        System.out.println("---------DEMO---------");
        System.out.println("\n--Print movies by given genre Romance:");
        dl.printMoviesByGenre("Romance");
        System.out.println("\n--Movies By Rating");
        dl.printMoviesByRating();
        System.out.println();
        System.out.println("\n--Movies by Review Count");
        dl.printMoviesByReviewsCount();

        System.out.println("\n--Top 5 Movies by genre: ");

        dl.printTopMoviesByGenre("Action");
        System.out.println();
        dl.printTopMoviesByGenre("Crime");

        System.out.println("\n--Average Rating By User");
        dl.printAverageRatingByUser();

        System.out.println("\n--High ranking movies");
        dl.printHighAcceptingMovies();

        System.out.println("\n--Recommend new movies--");
        Recommender r = new Recommender(dl.userListMovies, dl.moviesByGenre);
        System.out.println();
        System.out.println("Collaborative Filtering (User-Based) for user: moviegeek");
        for(Movie m :  r.recommendByUserSimilarity(dl.getUserByUsername("moviegeek"))){
            System.out.println(m);
        }
        System.out.println();
        System.out.println("Content-Based Filtering for user: moviegeek");
        for(Movie m: r.recommendByContent(dl.getUserByUsername("moviegeek"))){
            System.out.println(m);
        }

        System.out.println("\n---------END OF DEMO---------");

        Scanner in = new Scanner(System.in);

        boolean done = false;

        while (!done) {
            System.out.println("\n-------------- MENU --------------");
            System.out.println("1. Print movies by given genre");
            System.out.println("2. Sort movies by rating and review count");
            System.out.println("3. Top 5 movies by genre");
            System.out.println("4. Average rating by user");
            System.out.println("5. High ranking movies");
            System.out.println("6. Recommend new movies");
            System.out.println("0. Exit");
            System.out.println("----------------------------------");
            System.out.print("> ");
            String answer = in.next();
            in.nextLine();

            if (answer.equals("1")) {
                System.out.println(dl.genres); // case sensitive
                System.out.print("Genre? (Case Sensitive) ");


                String genre = in.nextLine();
                dl.printMoviesByGenre(genre);

            }

            else if (answer.equals("2")) {
                System.out.println("Sorted by rating: ");
                dl.printMoviesByRating();
                System.out.println();
                System.out.println("Sorted by review count: ");
                dl.printMoviesByReviewsCount();
            }
            else if (answer.equals("3")) {
                System.out.println(dl.genres);
                System.out.print("Genre? (Case Sensitive) ");
                String genre = in.nextLine();
                System.out.println("TOP 5 Movies by "+genre+": ");

                dl.printTopMoviesByGenre(genre );

            }else if (answer.equals("4")) {
                System.out.println(dl.usernamesCatalog);
                System.out.print("User? (Case Sensitive) ");
                String username = in.nextLine();
                boolean found = false;

                for (User u : dl.usersCatalog) {
                    if (u.getName().equals(username)) {
                        System.out.println("Average rating by " + username + ": " + u.getAverageRating());
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("User not found.");
                }
            }

            else if (answer.equals("5")) {
                dl.printHighAcceptingMovies();

            }else if (answer.equals("6")) {
                System.out.println(dl.usernamesCatalog);
                System.out.print("User? (Case Sensitive) ");
                String username = in.nextLine();
                boolean found = false;

                for (User u : dl.usersCatalog) {
                    if (u.getName().equals(username)) {

                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("User not found.");
                }else{
                    System.out.println("\n--Collaborative Filtering (User-Based) for user: "+ username + "--");
                    for(Movie m :  r.recommendByUserSimilarity(dl.getUserByUsername(username))){
                        System.out.println(m);
                    }
                    System.out.println("\n--Content-Based Filtering for user: "+ username+ "--");
                    for(Movie m: r.recommendByContent(dl.getUserByUsername(username))){
                        System.out.println(m);
                    }
                }
            }

            else if (answer.equals("0")) {
                done = true;
            }else
                System.out.println("Invalid choice");
        }



    }//main
}