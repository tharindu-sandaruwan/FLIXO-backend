package com.example.flixo.controller;

import com.example.flixo.controller.requestDTO.MovieRequestDTO;
import com.example.flixo.controller.responseDTO.MovieResponseDTO;
import com.example.flixo.model.Movie;
import com.example.flixo.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@RestController
public class MovieController {

    @Autowired
    private MovieService movieService;

    @PostMapping(value = "/movies")
    public String create(@ModelAttribute MovieRequestDTO movieRequestDTO) throws IOException {
        movieService.create(movieRequestDTO);
        return "Movie Created";
    }

    @GetMapping(value = "/movies")
    public List <MovieResponseDTO> getAll(){
        List <MovieResponseDTO> movieResponseDTOS = new ArrayList<>();
        List<Movie> movies = movieService.findAll();

        for (Movie movie :movies){
            MovieResponseDTO movieResponseDTO =new MovieResponseDTO();
            movieResponseDTO.setName(movie.getName());
            movieResponseDTO.setCountry(movie.getCountry());
            movieResponseDTO.setYear(movie.getYear());
            movieResponseDTO.setLanguage(movie.getLanguage());
            movieResponseDTO.setImageURL(movie.getImageURL());
            movieResponseDTOS.add(movieResponseDTO);

        }
        return movieResponseDTOS;
    }

    @PutMapping(value = "/movies/{movie-id}")
    public void updateById(@PathVariable ("movie-id") long movieId , @RequestBody MovieRequestDTO movieRequestDTO){
        movieService.updateById(movieId, movieRequestDTO);
    }

    @DeleteMapping(value = "/movies/{movie-id}")
    public void deleteByid(@PathVariable ("movie-id") long movieId){
        movieService.deleteById(movieId);
    }


}
