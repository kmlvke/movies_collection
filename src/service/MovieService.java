package service;

import com.google.gson.Gson;
import model.MovieCollection;

import java.io.IOException;
import java.io.FileReader;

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
}
