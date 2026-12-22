
package com.tastematch.backend.service;

import com.tastematch.backend.model.Movie;
import org.springframework.stereotype.Service;
import com.tastematch.backend.repository.MovieRepository;
import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public Optional<Movie> getMovieById(Long id) {
        return movieRepository.findById(id);
    }
}
