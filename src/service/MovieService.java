package service;

import com.google.gson.Gson;
import model.Movie;
import model.MovieCollection;

import java.io.IOException;
import java.io.FileReader;
import java.util.List;

public class MovieService {

    private MovieCollection movieCollection;

    public void loadMovies(){

        try (FileReader reader = new FileReader("movies.json")){
            movieCollection = new Gson().fromJson(reader, MovieCollection.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public MovieCollection getMovieCollection() {
        return movieCollection;
    }

    public void setMovieCollection(MovieCollection movieCollection) {
        this.movieCollection = movieCollection;
    }

    public List<Movie> getAllMovies() {
        return movieCollection.getMovies();
    }

    public Movie findMovieByName(String name) {
        for(Movie movie : getAllMovies()) {
            if(movie.getName().equalsIgnoreCase(name)) {
                return movie;
            }
        }
        return null;
    }

    public int getMovieCount() {
        return getAllMovies().size();
    }

    public Movie getMovieByIndex(int index) {
        return getAllMovies().get(index);
    }
}
