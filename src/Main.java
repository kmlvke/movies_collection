import service.MovieService;
import ui.MovieMenu;

public class Main {

    public static void main(String[] args) {

        MovieService movieService = new MovieService();

        movieService.loadMovies();

        MovieMenu movieMenu = new MovieMenu(movieService);

        movieMenu.start();
    }
}