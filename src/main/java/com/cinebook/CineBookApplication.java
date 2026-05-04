package com.cinebook;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.cinebook.model.Movie;
import com.cinebook.service.MovieService;

@SpringBootApplication
public class CineBookApplication {

    public static void main(String[] args) {
        SpringApplication.run(CineBookApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(MovieService movieService) {
        return args -> {
            if (movieService.getAllMovies().isEmpty()) {

                movieService.saveMovie(createMovie("Jana Nayagan", "tamil", "Drama", "U/A", "2h 40m", 150, "./assets/jana_nayagan.jpg"));
                movieService.saveMovie(createMovie("LIK", "tamil", "Action", "U/A", "2h 10m", 120, "./assets/lik.jpg"));
                movieService.saveMovie(createMovie("Comali", "tamil", "Comedy", "U", "2h 35m", 130, "./assets/comali.jpg"));
                movieService.saveMovie(createMovie("Vikram", "tamil", "Action", "U/A", "2h 55m", 180, "./assets/vikram.jpg"));
                movieService.saveMovie(createMovie("Master", "tamil", "Thriller", "U/A", "2h 59m", 160, "./assets/master.jpg"));

                movieService.saveMovie(createMovie("Dunki", "hindi", "Comedy/Drama", "U/A", "2h 41m", 200, "./assets/dunki.jpg"));
                movieService.saveMovie(createMovie("Munjya", "hindi", "Horror/Comedy", "U/A", "2h 10m", 180, "./assets/munjya.jpg"));
                movieService.saveMovie(createMovie("Ra.One", "hindi", "Sci-Fi", "U/A", "2h 35m", 150, "./assets/raone.jpg"));
                movieService.saveMovie(createMovie("Pathaan", "hindi", "Action", "U/A", "2h 26m", 220, "./assets/pathaan.jpg"));
                movieService.saveMovie(createMovie("Jawan", "hindi", "Action", "U/A", "2h 49m", 220, "./assets/jawan.jpg"));

                movieService.saveMovie(createMovie("One Piece Film Red", "english", "Anime", "U/A", "1h 55m", 250, "./assets/onepiecefilmred.jpg"));
                movieService.saveMovie(createMovie("The Mummy", "english", "Adventure", "U/A", "2h 18m", 180, "./assets/mummy.jpg"));
                movieService.saveMovie(createMovie("Inception", "english", "Sci-Fi", "U/A", "2h 28m", 200, "./assets/inception.jpg"));
                movieService.saveMovie(createMovie("Avatar 2", "english", "Sci-Fi", "U/A", "3h 12m", 300, "./assets/avatar2.jpg"));
                movieService.saveMovie(createMovie("Oppenheimer", "english", "Biography", "R", "3h 00m", 280, "./assets/oppenheimer.jpg"));

                movieService.saveMovie(createMovie("Pallichattambi", "malayalam", "Drama", "U", "2h 10m", 140, "./assets/pallichattambi.jpg"));
                movieService.saveMovie(createMovie("Minnal Murali", "malayalam", "Superhero", "U/A", "2h 38m", 160, "./assets/minnal_murali.jpg"));
                movieService.saveMovie(createMovie("Rekhachithram", "malayalam", "Thriller", "U/A", "2h 05m", 150, "./assets/rekhachithram.jpg"));
                movieService.saveMovie(createMovie("Lucifer", "malayalam", "Political", "U/A", "2h 54m", 170, "./assets/lucifer.jpg"));
                movieService.saveMovie(createMovie("Premalu", "malayalam", "Comedy,Romance", "U/A", "2h 32m", 260, "./assets/premalu.jpg"));

                movieService.saveMovie(createMovie("Funky", "telugu", "Romance", "U", "2h 10m", 140, "./assets/funky.jpg"));
                movieService.saveMovie(createMovie("Geetha Govindam", "telugu", "Romance", "U/A", "2h 22m", 150, "./assets/geetha_govindam.jpg"));
                movieService.saveMovie(createMovie("Dear Comrade", "telugu", "Romance", "U/A", "2h 59m", 160, "./assets/dear_comrade.jpg"));
                movieService.saveMovie(createMovie("Rangasthalam", "telugu", "Action", "U/A", "3h 07m", 250, "./assets/rangasthalam.jpg"));
                movieService.saveMovie(createMovie("Baahubali 2", "telugu", "Action", "U/A", "2h 47m", 220, "./assets/bahubali2.jpg"));

                System.out.println("✅ 25 Movies seeded successfully!");
            }
        };
    }

    private Movie createMovie(String title, String lang, String genre, String cert, String duration, int price, String img) {
        Movie m = new Movie();
        m.setTitle(title);
        m.setLang(lang);
        m.setGenre(genre);
        m.setCert(cert);
        m.setDuration(duration);
        m.setPrice(price);
        m.setImg(img);
        return m;
    }
}