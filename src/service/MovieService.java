package service;

import com.google.gson.Gson;
import model.Actor;
import model.Director;
import model.Movie;
import model.MovieCollection;

import java.io.IOException;
import java.io.FileReader;
import java.util.*;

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

    public List<Movie> findMoviesByName(String query) {
        List<Movie> result = new ArrayList<>();

        for (Movie movie : getAllMovies()) {
            if (movie.getName().toLowerCase().contains(query.toLowerCase())) {
                result.add(movie);
            }
        }

        return result;
    }

    public List<Movie> findMoviesByActor(String actorName) {
        List<Movie> result = new ArrayList<>();

        for (Movie movie : getAllMovies()) {
            for (Actor actor : movie.getCast()) {
                if (actor.getFullName().equalsIgnoreCase(actorName)) {
                    result.add(movie);
                }
            }
        }

        return result;
    }

    public List<Movie> findMoviesByDirector(String directorName) {
        List<Movie> result = new ArrayList<>();

        for (Movie movie : getAllMovies()) {
            if (movie.getDirector().getFullName().equalsIgnoreCase(directorName)) {
                result.add(movie);
            }
        }

        return result;
    }

    public List<Movie> findMoviesByYear(int year) {
        List<Movie> result = new ArrayList<>();

        for (Movie movie : getAllMovies()) {
            if (movie.getYear() == year) {
                result.add(movie);
            }
        }

        return result;
    }

    public Map<String, String> getMoviesAndRolesByActor(String actorName) {
        Map<String, String> result = new HashMap<>();

        for (Movie movie : getAllMovies()) {
            for (Actor actor : movie.getCast()) {
                if (actor.getFullName().equalsIgnoreCase(actorName)) {
                    result.put(movie.getName(), actor.getRole());
                }
            }
        }

        return result;
    }

    public Set<String> getAllActors() {
        Set<String> actors = new TreeSet<>();

        for (Movie movie : getAllMovies()) {
            for (Actor actor : movie.getCast()) {
                actors.add(actor.getFullName());
            }
        }

        return actors;
    }

    public List<Movie> sortMoviesByYear(boolean ascending) {
        List<Movie> result = new ArrayList<>(getAllMovies());

        if (ascending) {
            result.sort(Comparator.comparingInt(Movie::getYear));
        } else {
            result.sort(Comparator.comparingInt(Movie::getYear).reversed());
        }

        return result;
    }

    public List<Movie> sortMoviesByName(boolean ascending) {
        List<Movie> result = new ArrayList<>(getAllMovies());

        if (ascending) {
            result.sort(Comparator.comparing(Movie::getName, String.CASE_INSENSITIVE_ORDER));
        } else {
            result.sort(Comparator.comparing(Movie::getName, String.CASE_INSENSITIVE_ORDER).reversed());
        }

        return result;
    }

    public List<Movie> sortMoviesByDirector(boolean ascending) {
        List<Movie> result = new ArrayList<>(getAllMovies());

        Comparator<Movie> comparator = Comparator.comparing(
                movie -> movie.getDirector().getFullName(),
                String.CASE_INSENSITIVE_ORDER
        );

        if (!ascending) {
            comparator = comparator.reversed();
        }

        result.sort(comparator);

        return result;
    }
}
