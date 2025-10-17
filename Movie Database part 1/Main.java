// Main.java
import java.util.*;

/**
  ΕΛΕΝΗ ΕΥΘΥΜΙΟΠΟΥΛΟΥ - 3240052 - [p3240052@aueb.gr]
  ΓΕΩΡΓΟΣ ΓΙΑΝΝΟΠΟΥΛΟΣ - 3240024 - [p3240024@aueb.gr]
 **/
public class Main {
    public static void main(String[] args) {

        //Creating some movies
        Movie m1 = new Movie("Inception", 2010, List.of("Sci-Fi", "Action"),"Christopher Nolan");
        Movie m2 = new Movie("Predestination", 2014, List.of("Sci-Fi", "Action"),"Michael Spierig");
        Movie m3 = new Movie("Memento", 2000, List.of("Thriller"), "Christopher Nolan");
        Movie m4 = new Movie("The Matrix", 1999, List.of("Sci-Fi", "Action"), "The Wachowskis");
        Movie m5 = new Movie("The Prestige", 2006, List.of("Drama", "Mystery"), "Christopher Nolan");
        Movie m6 = new Movie("Arrival", 2016, List.of("Sci-Fi", "Drama"), "Denis Villeneuve");
        Movie m7 = new Movie("Interstellar", 2014, List.of("Sci-Fi", "Drama"), "Christopher Nolan");
        Movie m8 = new Movie("Blade Runner 2049", 2017, List.of("Sci-Fi", "Mystery"), "Denis Villeneuve");
        Movie m9 = new Movie("Tenet", 2020, List.of("Action", "Sci-Fi"), "Christopher Nolan");
        Movie m10 = new Movie("Gone Girl", 2014, List.of("Thriller", "Mystery"), "David Fincher");
        Movie m11 = new Movie("Shutter Island", 2010, List.of("Thriller", "Mystery"), "Martin Scorsese");
        Movie m12 = new Movie("The Social Network", 2010, List.of("Drama", "Biography"), "David Fincher");
        Movie m13 = new Movie("Her", 2013, List.of("Romance", "Sci-Fi", "Drama"), "Spike Jonze");
        Movie m14 = new Movie("Ex Machina", 2014, List.of("Sci-Fi", "Thriller"), "Alex Garland");
        Movie m15 = new Movie("Whiplash", 2014, List.of("Drama", "Music"), "Damien Chazelle");
        Movie m16 = new Movie("Prisoners", 2013, List.of("Thriller", "Crime"), "Denis Villeneuve");

        //Some users
        User u1 = new User("alice");
        VerifiedUser u2 = new VerifiedUser("john");
        User u3 = new User("emma");
        VerifiedUser u4 = new VerifiedUser("sophia");
        VerifiedUser u5 = new VerifiedUser("liam");
        User u6 = new User("mike");
        User u7 = new User("nina");
        VerifiedUser u8 = new VerifiedUser("ethan");
        VerifiedUser u9 = new VerifiedUser("olivia");

        //And some reviews
        Review r1 = new BasicReview(u1, 9, "Mind-blowing!", m1);
        Review r2 = new VerifiedReview(u2, 8, "Fantastic!", m2);
        Review r3 = new VerifiedReview(u2, 8, "Fantastic!", m3);
        Review r4 = new BasicReview(u3, 10, "A classic!", m4);
        Review r5 = new VerifiedReview(u4, 9, "Incredible visuals and story.", m5);
        Review r6 = new VerifiedReview(u5, 7, "Thought-provoking!", m6);
        Review r7 = new BasicReview(u3, 6, "Too slow for my taste.", m6);
        Review r8 = new BasicReview(u6, 10, "Absolutely stunning!", m7);
        Review r9 = new VerifiedReview(u8, 9, "Visually breathtaking and emotional.", m8);
        Review r10 = new VerifiedReview(u9, 7, "Complex but rewarding.", m9);
        Review r11 = new BasicReview(u7, 8, "Dark and gripping.", m10);
        Review r12 = new VerifiedReview(u8, 9, "Mind-bending mystery!", m11);
        Review r13 = new VerifiedReview(u9, 8, "Brilliantly written!", m12);
        Review r14 = new BasicReview(u7, 9, "Beautiful and thought-provoking.", m13);
        Review r15 = new VerifiedReview(u9, 8, "Creepy and smart!", m14);
        Review r16 = new VerifiedReview(u8, 10, "Incredible tension and music!", m15);
        Review r17 = new BasicReview(u6, 9, "Deep and disturbing.", m16);

        //Adding them to the movies
        m1.addReview(r1);
        m2.addReview(r2);
        m3.addReview(r3);
        m4.addReview(r4);
        m5.addReview(r5);
        m6.addReview(r6);
        m6.addReview(r7);
        m7.addReview(r8);
        m8.addReview(r9);
        m9.addReview(r10);
        m10.addReview(r11);
        m11.addReview(r12);
        m12.addReview(r13);
        m13.addReview(r14);
        m14.addReview(r15);
        m15.addReview(r16);
        m16.addReview(r17);

        //Also to the users
        u1.addReview(r1);
        u2.addReview(r2);
        u2.addReview(r3);
        u3.addReview(r4);
        u3.addReview(r7);
        u4.addReview(r5);
        u5.addReview(r6);
        u6.addReview(r8);
        u6.addReview(r17);
        u7.addReview(r11);
        u7.addReview(r14);
        u8.addReview(r9);
        u8.addReview(r12);
        u8.addReview(r16);
        u9.addReview(r10);
        u9.addReview(r13);
        u9.addReview(r15);

        //Scanner
        Scanner in = new Scanner(System.in);


        System.out.println("\n----- Begining of Demo -----");

        // Demo 1: Basic information
        System.out.println("\n--- DEMO 1: Basic Information ---");
        System.out.println("# Movie " + m1.getTitle() + " Details:");
        m1.printDetails();
        System.out.println();
        System.out.println("# User " + u1.getUsername() + " Details:");
        u1.printDetails();
        System.out.println();
        System.out.println("# Review of " + r1.getUser().getUsername() + " Details:");
        r1.printDetails();

        // Demo 2: Average ratings
        System.out.println("\n--- DEMO 2: Average Ratings ---");
        System.out.println("Inception average rating: " + m1.getAverageRating());
        System.out.println("Predestination average rating: " + m2.getAverageRating());
        System.out.println("Memento average rating: " + m3.getAverageRating());
        System.out.println("Matrix average rating: " + m4.getAverageRating());
        System.out.println("The Prestige average rating: " + m5.getAverageRating());
        System.out.println("Arrival average rating: " + m6.getAverageRating());

        // Demo 3: Related movies
        System.out.println("\n--- DEMO 3: Related Movies ---");
        System.out.println("# Movies related to Inception:");
        for(Map.Entry<String, List<Movie>> entry : Catalog.getMovieByTitle("Inception").getRelatedMovies().entrySet()){
            System.out.println("By " + entry.getKey() +" : " + " " + entry.getValue());

        }

        // Demo 4: User reviews
        System.out.println("\n--- DEMO 4: User Reviews ---");
        System.out.println("# Reviews by john:");
        for (Review r : u2.getReviews()) {
            System.out.print("-");
            r.printDetails();
        }

        // Demo 5: Search
        System.out.println("\n--- DEMO 5: Search Functionality ---");
        System.out.println("# Movies by Christopher Nolan:");
        for (Movie m : Catalog.getMovieByDirector("Christopher Nolan")) {
            System.out.println("- " + m.getTitle());
        }

        System.out.println("\nSci-Fi movies:");
        for (Movie m : Catalog.getMovieByGenre("Sci-Fi")) {
            System.out.println(m);
        }

        // Demo 6: Sorting
        int i = 1;
        System.out.println("\n----- DEMO 6: Sorting -----");
        List<Movie> allMovies = new ArrayList<>(Catalog.getMoviesCatalog());

        System.out.println("# Movies sorted by rating (highest first):");
        allMovies.sort(MovieComparator.byRating());
        for (Movie m : allMovies) {
            System.out.println(i + ". " + m);
            i++;
        }
        i = 1;
        System.out.println("\n# Movies sorted by year (oldest first):");
        allMovies.sort(MovieComparator.byYear());
        for (Movie m : allMovies) {
            System.out.println(i + ". " + m);
            i++;
        }

        // Demo 7: Top movies
        System.out.println("\n----- DEMO 7: Top Movies -----");
        System.out.println("# Top Sci-Fi movies:");

        Catalog.getMoviesCatalog().sort(MovieComparator.byRating());
        i = 1;
        for (Movie m : Catalog.getMoviesCatalog()) {
            if (m.getGenresList().contains("Sci-Fi")){
                System.out.println(i + ". " + m);
                i++;
            }
        }

        System.out.println("\n# Top movies by Christopher Nolan:");
        i = 1;
        Catalog.getMoviesCatalog().sort(MovieComparator.byRating());
        for (Movie m : Catalog.getMoviesCatalog()) {
            if (m.getDirector().contains("Christopher Nolan")){
                System.out.println(i + ". " + m);
                i++;

            }
        }

        System.out.println("\n----- Demo Completed -----");
        System.out.println("Please press enter to exit Demo and continue with the application ");
        in.nextLine();

        boolean done = false;

        while (!done){
            String operation;
            String title;
            System.out.println("\n-------------- MENU --------------");
            System.out.println("1. Insert: Movie / User / Review");
            System.out.println("2. Average rating for each: Movie / Director ");
            System.out.println("3. Search movies by: Title / Genre / Average Rating / Director");
            System.out.println("4. Top movies for each: Genre / Year / Director"); //Me periorismous sto ypomenoy
            System.out.println("5. Related Moves by: Genre and Director");
            System.out.println("6. Sort by: Year / Average Rating / Title");
            System.out.println("7. Search Reviews by: User / Movie");
            System.out.println("8. List Movies / Users / Reviews");
            System.out.println("0. Exit");
            System.out.println("----------------------------------");
            System.out.print("> ");
            String answer = in.next();
            in.nextLine(); //Consumes enter
            if (answer.equals ("1")){
                System.out.println("Insert:");
                System.out.println("M: Movie");
                System.out.println("U: User");
                System.out.println("R: Review");
                System.out.print("> ");
                operation = in.next();
                in.nextLine();//Consumes enter
                if(operation.equalsIgnoreCase("m")){
                    System.out.print("Title: ");
                    title = in.nextLine();
                    System.out.print("Year: ");
                    int year = in.nextInt();
                    in.nextLine();
                    System.out.print("Genre: ");
                    String g = in.nextLine();
                    List<String> genre = List.of(g.split("[ ,]+"));
                    System.out.print("Director: ");
                    String director = in.nextLine();
                    //It is added automatically into the Catalog through the constructor
                    new Movie(title, year, genre, director);
                    System.out.println("Movie Inserted Successfully");
                }
                else if(operation.equalsIgnoreCase("u")){
                    System.out.print("Name: ");
                    String name = in.nextLine();

                    if(Catalog.getUserUsernames().contains(name)){
                        System.out.println("This name already exists");
                    }else{
                        System.out.print("Verified? (Y/N) ");
                        operation = in.nextLine();
                        if(operation.equalsIgnoreCase("y")){
                            new VerifiedUser(name);
                        }else{
                            new User(name);
                        }
                        System.out.println("User Created Successfully");
                    }


                }
                else if(operation.equalsIgnoreCase("r")){
                    System.out.println("Users " +Catalog.getUserUsernames());
                    System.out.print("User name: ");
                    String username = in.nextLine();
                    User user = null;
                    if(Catalog.getUserUsernames().contains(username)){
                        System.out.println("User Found!");
                        user = Catalog.getUser(username);
                    }else{
                        System.out.println("User not found, Please try again");
                        continue;
                    }
                    System.out.println("Movies: " + Catalog.getMovieTitles());
                    System.out.print("Movie Title: ");
                    title = in.nextLine();
                    Movie movie = null;
                    if(Catalog.getMovieTitles().contains(title)){
                        System.out.println("Movie Found!");
                        movie = Catalog.getMovieByTitle(title);
                    }else{
                        System.out.println("Movie not found, Please try again");
                    }
                    System.out.print("Rating: ");
                    double rating = in.nextDouble();
                    in.nextLine(); //consumes enter
                    System.out.print("Comment: ");
                    String comment = in.nextLine();
                    if(user instanceof VerifiedUser){
                        user.addReview(new VerifiedReview(user, rating, comment, movie));
                    } else{
                        user.addReview(new BasicReview(user, rating, comment, movie));
                    }
                }


            } // Insert: Movie / User / Review
            else if (answer.equals ("2")){
                System.out.println("M: Movie");
                System.out.println("D: Director");
                System.out.print("> ");
                operation = in.nextLine();
                if(operation.equalsIgnoreCase("m")){
                    System.out.println("Movies: " + Catalog.getMovieTitles() );
                    System.out.print("Movie Title (Case Sensitive): ");
                    title = in.nextLine();
                    if(Catalog.getMovieTitles().contains(title)){
                        System.out.println("Movie found");
                        System.out.println("Average rating for movie " + title +" : " + Catalog.getMovieByTitle(title).getAverageRating());
                    }else {
                        System.out.println("Movie not found");
                    }
                }else if(operation.equalsIgnoreCase("d")){
                    System.out.println("Directors: " + Catalog.getDirectorsCatalog());
                    System.out.print("Director (Case Sensitive): ");
                    String d = in.nextLine();
                    if(Catalog.getDirectorsCatalog().contains(d)){
                        System.out.println("Director found");
                        System.out.println("Average rating for director " + d + " : " + Catalog.getDirectorAverageRating(d));
                    }else{
                        System.out.println("Director not found, please try again");
                    }
                }else{
                    System.out.println("Invalid input, please try again");
                }

            } // Average rating for each: Movie / Director
            else if (answer.equals ("3")){
                System.out.println("Search by:");
                System.out.println("T: Title");
                System.out.println("G: Genre");
                System.out.println("A: Average Rating");
                System.out.println("D: Director");
                System.out.print("> ");
                operation = in.nextLine();
                //By title
                if(operation.equalsIgnoreCase("t")){
                    System.out.println("Movies: " + Catalog.getMovieTitles());
                    System.out.print("Title (Case Sensitive): ");
                    title = in.nextLine();
                    if(Catalog.getMovieTitles().contains(title)){
                        System.out.println(Catalog.getMovieByTitle(title));
                    }else{
                        System.out.println("Movie not found, please try again");
                    }
                } else if (operation.equalsIgnoreCase("g")) {
                    //By genre
                    System.out.println("Genres Catalog: " + Catalog.getGenresCatalog());
                    System.out.print("Genre (Case Sensitive): ");
                    String genre = in.nextLine();
                    if(Catalog.getGenresCatalog().contains(genre)){
                        for(Movie m : Catalog.getMovieByGenre(genre)){
                            System.out.println(m);
                        }
                    }else{
                        System.out.println("Genre not found, please try again");
                    }
                } else if (operation.equalsIgnoreCase("a")) {
                    //By average rating
                    System.out.print("Average Rating: ");
                    Double rating = in.nextDouble();
                    if(!Catalog.getMovieByRating(rating).isEmpty()){
                        for(Movie m : Catalog.getMovieByRating(rating)){
                            System.out.println(m);
                        }
                    }else{
                        System.out.println("None of the movies has an average rating of" + rating);
                    }
                } else if (operation.equalsIgnoreCase("d")) {
                    System.out.println("Directors Catalog: " + Catalog.getDirectorsCatalog());
                    System.out.print("Director (Case sensitive): ");
                    String director = in.nextLine();
                    if(Catalog.getDirectorsCatalog().contains(director)){
                        for(Movie m : Catalog.getMovieByDirector(director)){
                            System.out.println(m);
                        }
                    }else {
                        System.out.println("Director not found, please try again");
                    }
                }else {
                    System.out.println("Invalid input, please try again");
                }
            } // Search movies by: Title / Genre / Average Rating / Director
            else if (answer.equals ("4")){
                System.out.println("Top Movies by:");
                System.out.println("G: Genre");
                System.out.println("Y: Year");
                System.out.println("D: Director");
                System.out.print("> ");

                operation = in.nextLine();
                List<Movie> filteredMovies = new ArrayList<>();
                String label = "";

                if (operation.equalsIgnoreCase("g")){
                    System.out.println("Genres:");
                    System.out.println(Catalog.getGenresCatalog());
                    System.out.print("Genre to look up? (Case Sensitive): ");
                    String genre = in.nextLine();
                    for (Movie m : Catalog.getMoviesCatalog()) {
                        if (m.getGenresList().contains(genre)) {
                            filteredMovies.add(m);
                        }
                    }
                    label = genre;
                }else if (operation.equalsIgnoreCase("y")){
                    System.out.print("Year to look up? ");
                    int year = Integer.parseInt(in.nextLine());
                    for (Movie m : Catalog.getMoviesCatalog()) {
                        if (m.getYear() == year) {
                            filteredMovies.add(m);
                        }
                    }
                    label = Integer.toString(year);
                }else if (operation.equalsIgnoreCase("d")){
                    System.out.println("Directors:");
                    System.out.println(Catalog.getDirectorsCatalog());
                    System.out.print("Director to look up? (Case Sensitive): ");
                    String director = in.nextLine();
                    for (Movie m : Catalog.getMoviesCatalog()) {
                        if (m.getDirector().equalsIgnoreCase(director)) {
                            filteredMovies.add(m);
                        }
                    }
                    label = director;
                }else {
                    System.out.println("Invalid option.");
                    return;
                }

                if(!filteredMovies.isEmpty()) {
                    filteredMovies.sort(MovieComparator.byRating());
                    System.out.println("\nTop movie(s) for " + label + ":");
                    if (filteredMovies.size()<10){
                        for (Movie m : filteredMovies) {
                            System.out.println(m.getTitle() + " - Rating: " + m.getAverageRating());
                        }
                    }else{
                        for (i = 0; i < 10; i++) {
                            Movie m = filteredMovies.get(i);
                            System.out.println(m.getTitle() + " - Rating: " + m.getAverageRating());
                        }
                    }
                }else{
                    System.out.println("No movies found for " + label);
                }

            } // Top movies for each: Genre / Year / Director
            else if (answer.equals ("5")){
                System.out.println("Catalog:");
                System.out.println(Catalog.getMovieTitles());
                System.out.print("Select Movie (Case Sensitive): ");
                title = in.nextLine();

                if(!Catalog.getMovieTitles().contains(title)){
                    System.out.println("Movie not found, please try again");
                }else {
                    for(Map.Entry<String, List<Movie>> entry : Catalog.getMovieByTitle(title).getRelatedMovies().entrySet()){
                        if(entry.getValue().isEmpty()){
                            System.out.println("By " + entry.getKey() + " : No related movies");
                        }else{
                            System.out.println("By " + entry.getKey() +" : " + " " + entry.getValue());
                        }
                    }
                }
            } // Related Moves by: Genre and Director
            else if (answer.equals ("6")){
                System.out.println("Sort by: ");
                System.out.println("Y: Year");
                System.out.println("A: Average Rating");
                System.out.println("T: Title");
                System.out.print("> ");
                operation = in.nextLine();

                List<Movie> sortedBySomething = new ArrayList<>(Catalog.getMoviesCatalog());
                if(operation.equalsIgnoreCase("y")){

                    sortedBySomething.sort(MovieComparator.byYear());
                }else if(operation.equalsIgnoreCase("a")){
                    sortedBySomething.sort(MovieComparator.byRating());

                }else if(operation.equalsIgnoreCase("t")){
                        sortedBySomething.sort(MovieComparator.byTitle());

                }else{
                    System.out.println("Invalid input, please try again");
                    continue; //Doesn't print the movies above
                }
                int position = 1;
                for(Movie m : sortedBySomething) {
                    System.out.println(position + ". " + m);
                    position ++;
                }

            } // Sort by: Year / Average Rating / Title
            else if (answer.equals("7")) {
                System.out.println("Reviews by:");
                System.out.println("U: User");
                System.out.println("M: Movie");
                System.out.print("> ");
                operation = in.nextLine();

                if(operation.equalsIgnoreCase("u")){
                    System.out.println("Catalog of Users:");
                    System.out.println(Catalog.getUserUsernames());
                    System.out.print("Username (Case Sensitive): ");
                    String username = in.nextLine();
                    if(Catalog.getUserUsernames().contains(username)){
                        System.out.println("Reviews of " + Catalog.getUser(username));
                        if(Catalog.getUser(username).getReviews().isEmpty()){
                            System.out.println("There are no reviews for user " + username);
                            continue;
                        }
                        for(Review r : Catalog.getUser(username).getReviews()){
                            System.out.println(r + " and commented: " + '"' + r.getComment() + '"');
                        }
                    }else{
                        System.out.println(username +" doesn't exist, please try again");
                    }
                } else if (operation.equalsIgnoreCase("m")) {
                    System.out.println("Movies Catalog:");
                    System.out.println(Catalog.getMovieTitles());
                    System.out.print("Movie title (Case Sensitive): ");
                    title = in.nextLine();
                    if(Catalog.getMovieTitles().contains(title)){
                        System.out.println("Reviews of " + title);
                        if(Catalog.getMovieByTitle(title).getReviews().isEmpty()){
                            System.out.println("There are no reviews for movie " + title);
                            continue;
                        }
                        for(Review r: Catalog.getMovieByTitle(title).getReviews()){
                            System.out.println(r + " and commented: " + '"' + r.getComment() + '"');
                        }
                    }else{
                        System.out.println(title +" doesn't exist, please try again");
                    }
                }else System.out.println("Invalid input, please try again");
            } // Search Reviews by: User / Movie
            else if (answer.equals("8")) {
                System.out.println("M: Movies");
                System.out.println("U: Users");
                System.out.println("R: Reviews");
                System.out.print("> ");
                operation = in.nextLine();

                if(operation.equalsIgnoreCase("m")){
                    Catalog.printMovies();
                }else if(operation.equalsIgnoreCase("u")){
                    Catalog.printUsers();
                }else if(operation.equalsIgnoreCase("r")){
                    Catalog.printReviews();
                }else System.out.println("Invalid input, please try again");
            } // List Movies / Users / Reviews
            else if (answer.equals("0")) {
                in.close();
                done = true;
            }
            else{
                System.out.println("Invalid input, please try again");
            }
        }
    }

}