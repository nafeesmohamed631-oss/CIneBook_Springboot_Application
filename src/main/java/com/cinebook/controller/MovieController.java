package com.cinebook.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.cinebook.model.Movie;
import com.cinebook.service.MovieService;
import java.util.List;

@RestController
@RequestMapping("/api/movies")
@CrossOrigin(origins = "*")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @GetMapping
    public List<Movie> getAllMovies() {
        return movieService.getAllMovies();
    }

    @GetMapping("/lang/{lang}")
    public List<Movie> getMoviesByLang(@PathVariable String lang) {
        return movieService.getMoviesByLang(lang);
    }

    @GetMapping("/search")
    public List<Movie> searchMovies(@RequestParam String title) {
        return movieService.searchMovies(title);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable Long id) {
        Movie movie = movieService.getMovieById(id);
        if (movie != null) return ResponseEntity.ok(movie);
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public Movie addMovie(@RequestBody Movie movie) {
        return movieService.saveMovie(movie);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Movie> updateMovie(@PathVariable Long id, @RequestBody Movie movieDetails) {
        Movie movie = movieService.getMovieById(id);
        if (movie != null) {
            movie.setTitle(movieDetails.getTitle());
            movie.setLang(movieDetails.getLang());
            movie.setGenre(movieDetails.getGenre());
            movie.setCert(movieDetails.getCert());
            movie.setDuration(movieDetails.getDuration());
            movie.setPrice(movieDetails.getPrice());
            movie.setImg(movieDetails.getImg());
            return ResponseEntity.ok(movieService.saveMovie(movie));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMovie(@PathVariable Long id) {
        Movie movie = movieService.getMovieById(id);
        if (movie != null) {
            movieService.deleteMovie(id);
            return ResponseEntity.ok(java.util.Map.of("success", true, "message", "Movie deleted successfully"));
        }
        return ResponseEntity.notFound().build();
    }
}
