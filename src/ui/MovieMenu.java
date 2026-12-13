
package ui;

import model.Movie;
import service.MovieService;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MovieMenu {

    private final MovieService movieService;
    private final Scanner scanner;

    public MovieMenu(MovieService movieService) {
        this.movieService = movieService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;

        while (running) {
            print("\n===== MOVIE COLLECTION =====");
            print("1. Показать все фильмы");
            print("2. Найти фильм по названию");
            print("3. Найти фильмы по части названия");
            print("4. Найти фильмы по актёру");
            print("5. Найти фильмы по режиссёру");
            print("6. Найти фильмы по году");
            print("7. Получить фильмы и роли актёра");
            print("8. Показать всех актёров");
            print("9. Сортировка фильмов");
            print("0. Выход");

            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    showAllMovies();
                    break;

                case "2":
                    findMovieByName();
                    break;

                case "3":
                    findMoviesByName();
                    break;

                case "4":
                    findMoviesByActor();
                    break;

                case "5":
                    findMoviesByDirector();
                    break;

                case "6":
                    findMoviesByYear();
                    break;

                case "7":
                    showMoviesAndRolesByActor();
                    break;

                case "8":
                    showAllActors();
                    break;

                case "9":
                    sortMovies();
                    break;

                case "0":
                    running = false;
                    print("До свидания!");
                    break;

                default:
                    print("Неверный выбор. Попробуйте снова.");
            }
        }
    }

    private void showAllMovies() {
        printMovies(movieService.getAllMovies());
    }

    private void findMovieByName() {
        System.out.print("Введите название фильма: ");
        String name = scanner.nextLine();

        Movie movie = movieService.findMovieByName(name);

        if (movie == null) {
            print("Фильм не найден.");
        } else {
            printMovie(movie);
        }
    }

    private void findMoviesByName() {
        System.out.print("Введите часть названия: ");
        String query = scanner.nextLine();

        List<Movie> movies = movieService.findMoviesByName(query);

        printMovies(movies);
    }

    private void findMoviesByActor() {
        System.out.print("Введите имя актёра: ");
        String actorName = scanner.nextLine();

        List<Movie> movies = movieService.findMoviesByActor(actorName);

        printMovies(movies);
    }

    private void findMoviesByDirector() {
        System.out.print("Введите имя режиссёра: ");
        String directorName = scanner.nextLine();

        List<Movie> movies = movieService.findMoviesByDirector(directorName);

        printMovies(movies);
    }

    private void findMoviesByYear() {
        System.out.print("Введите год выпуска: ");

        try {
            int year = Integer.parseInt(scanner.nextLine());

            List<Movie> movies = movieService.findMoviesByYear(year);

            printMovies(movies);

        } catch (NumberFormatException e) {
            print("Некорректный год.");
        }
    }

    private void showMoviesAndRolesByActor() {
        System.out.print("Введите имя актёра: ");
        String actorName = scanner.nextLine();

        Map<String, String> movies =
                movieService.getMoviesAndRolesByActor(actorName);

        if (movies.isEmpty()) {
            print("Актёр не найден.");
            return;
        }

        for (Map.Entry<String, String> entry : movies.entrySet()) {
            print("Фильм: " + entry.getKey());
            print("Роль: " + entry.getValue());
            print("--------------------------");
        }
    }

    private void showAllActors() {
        for (String actor : movieService.getAllActors()) {
            print(actor);
        }
    }

    private void sortMovies() {
        print("\n===== СОРТИРОВКА =====");
        print("1. По году");
        print("2. По названию");
        print("3. По режиссёру");

        System.out.print("Выберите способ сортировки: ");
        String sortChoice = scanner.nextLine();

        print("1. По возрастанию");
        print("2. По убыванию");

        System.out.print("Выберите направление: ");
        String direction = scanner.nextLine();

        boolean ascending;

        if (direction.equals("1")) {
            ascending = true;
        } else if (direction.equals("2")) {
            ascending = false;
        } else {
            print("Неверное направление сортировки.");
            return;
        }

        List<Movie> movies;

        switch (sortChoice) {
            case "1":
                movies = movieService.sortMoviesByYear(ascending);
                break;

            case "2":
                movies = movieService.sortMoviesByName(ascending);
                break;

            case "3":
                movies = movieService.sortMoviesByDirector(ascending);
                break;

            default:
                print("Неверный способ сортировки.");
                return;
        }

        printMovies(movies);
    }

    private void printMovies(List<Movie> movies) {
        if (movies.isEmpty()) {
            print("Фильмы не найдены.");
            return;
        }

        for (Movie movie : movies) {
            printMovie(movie);
        }
    }

    private void printMovie(Movie movie) {
        print("--------------------------");
        print("Название: " + movie.getName());
        print("Год: " + movie.getYear());
        print("Режиссёр: " + movie.getDirector().getFullName());
        print("Описание: " + movie.getDescription());
        print("--------------------------");
    }

    public void print(String str) {
        System.out.println(str);
    }
}
