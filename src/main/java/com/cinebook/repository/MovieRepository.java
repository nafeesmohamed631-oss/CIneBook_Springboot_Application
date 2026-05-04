package com.cinebook.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cinebook.model.Movie;
import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    List<Movie> findByLangIgnoreCase(String lang);
    List<Movie> findByTitleContainingIgnoreCase(String title);
}
