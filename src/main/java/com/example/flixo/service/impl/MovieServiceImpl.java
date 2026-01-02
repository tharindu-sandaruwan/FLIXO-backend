package com.example.flixo.service.impl;

import com.cloudinary.Cloudinary;
import com.example.flixo.controller.requestDTO.MovieRequestDTO;
import com.example.flixo.model.Movie;
import com.example.flixo.repository.MovieRepository;
import com.example.flixo.service.MovieService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
public class MovieServiceImpl implements MovieService {

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private Cloudinary cloudinary;

    @Override
    public Movie create(MovieRequestDTO movieRequestDTO) {
        Movie movie = new Movie();
        movie.setName(movieRequestDTO.getName());
        movie.setYear(movieRequestDTO.getYear());
        movie.setCountry(movieRequestDTO.getCountry());
        movie.setLanguage(movieRequestDTO.getLanguage());

        MultipartFile file = movieRequestDTO.getImageURL();
        if (file != null && !file.isEmpty()) {
            try {
                Map uploadResult = cloudinary.uploader().upload(
                        file.getBytes(),  // use file bytes
                        Map.of("public_id", UUID.randomUUID().toString())
                );
                movie.setImageURL(uploadResult.get("url").toString());
            } catch (Exception e) {
                e.printStackTrace();
                movie.setImageURL(null);
            }
        }

        return movieRepository.save(movie);
    }


    @Override
    public List<Movie> findAll() {

        List <Movie> movieList = movieRepository.findAll();
        return movieList;
    }

    @Override
    public Movie updateById(Long id, MovieRequestDTO movieRequestDTO) {
        Optional<Movie> movieOptional = movieRepository.findById(id);

        if(!movieOptional.isPresent()){
            System.out.println("Movie not found");
        }
        Movie movie = movieOptional.get();
        movie.setName(movieRequestDTO.getName());
        movie.setYear(movieRequestDTO.getYear());
        movie.setCountry(movieRequestDTO.getCountry());
        movie.setLanguage(movieRequestDTO.getLanguage());

        return movieRepository.save(movie);

    }

    @Override
    public void deleteById(Long id) {

        movieRepository.deleteById(id);
    }
}
