# Movie Database - Java Project

## Summary of the Project

This project is a JAVA application of a movie database made by two students of AUEB, where the user can evaluate movies and the application offers the ability to analyse and present the  given data. This project utilizes object oriented programming, polymorphism and the collections of JAVA to manage movies, users, and reviews.
At the beginning, a Demo is presented with some of the program's functions.
The user can then interact with the main program through the options menu.
 

## Main Features

- Movie management:Store and manage movie details (title, year, genres, director), search and sort movies
- Reviews: Users can submit ratings with comments and search for other users' ratings and comments
- Polymorphysm: Support for different review types (BasicReview, VerifiedReview) with weighted scores
- Functions: Calculate average rating, find top movies by genre, present related movies, etc.
- Interface: Single printing format for all objects via Printable
- Comparators: Compare movie based on some defintions

## Class Structure

- Movie.java: Represents a movie 
- Review.java: Abstract class for reviews
- BasicReview.java: Simple review, subclass of abstract Review
- VerifiedReview.java: Verified review with enhanced weight (1.2x), subclass of Rieview
- User.java: Represents a user
- VefifiedUser.java: User that implements verified reviews, subclass of User
- Printable.java: Interface for displaying information
- Main.java: Options menu + Demo that presents the application's functions
- Catalog.java: Temporary storage of program data

## Implementation Details

- Using collections:
	- List: moviesCatalog, usersCatalog, reviewsCataloh, movieTitles κ.α.
	- HashSet: genresCatalog, directorsCatalog (To avoid the repetition o data)
	- HashMap: relatedMovies (Key = Why they are related | value = Movies)
- Use of Polymorphim:
	- Abstract class: Review -- BasicReview / VerifiedReview the abstract method is implemented differently
	- Interface: Printable 
	- User / VerifiedUser: methods overlap
- Object-oriented design
- Compartaros for classifying movies with different criteria

