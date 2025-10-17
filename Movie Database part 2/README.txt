# Movie Database - Java Project

## Project Summary

This Java application simulates a movie review platform, which uses information from files. The system offers data analysis and presentation capabilities. The project leverages Java object-oriented programming, polymorphism, and collections to manage movies, users, and reviews.
At the beginning, a Demo is presented with some of the program's functions.
The user can then interact with the main program through the options menu.

## Main Features

- Movie Management: Store and manage movie details (title, year, genres) from a file.
- Movie Recommendation Implementation: User-Based and Content-Based Filtering.
- Functions: Calculate average rating, find top movies by genre, present related movies, etc.
- Comparators: Compare movies based on certain criteria.
- Exception management.

## Class Structure

- Movie.java: Represents a movie
- Review.java: Abstract class for reviews
- User.java: Represents a user 
- Main.java: Menu options + Demo that shows the application's functions
- DataLoader.java: Loading & temporary storage of the program's data with exception handling
- Recommender.java: Implements the two methods for movie recommendations

## Implementation Details

- Using collections: 
- HashSet: usersCatalog, moviesCatalog, usernamesCatalog, genres, movieTitlesCatalog (To avoid repeating elements)
- TreeMap: moviesByRating, moviesByReviewsCount (Which are sorted)
- HashMap: movieByGenre, userListMovies
- Applying queries:
- In loadFromCSV, when loading the given file
- Collaborative Filtering
- User-Based: using mse parameter
- Content-Based: Based on one's own favorite genres 
- Object-Oriented Design
- Compartaros for sorting movies by different criteria - byRating & byReviewCount

##  Demo
In the Demo you will see the following examples:
1. The movies with genre "Romance" loaded from the file
2. The movies by rating sorted in ascending order
3. The movies sorted by number of ratings in ascending order
4. The top 5 movies for the genres "Action", "Crime"
5. The average rating per user
6. Highly rated movies (Movies rated >7 by at least 80% of users who have seen them)
7. User-Based filtering for moviegeek user
8. Content-Based filtering for moviegeek user