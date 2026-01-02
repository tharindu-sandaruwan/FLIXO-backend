package com.example.flixo.service;

import com.example.flixo.controller.requestDTO.MovieRequestDTO;
import com.example.flixo.model.Movie;

import java.io.IOException;
import java.util.List;

public interface MovieService {

    Movie create (MovieRequestDTO movieRequestDTO) throws IOException;

    List <Movie> findAll();

    Movie updateById(Long id, MovieRequestDTO movieRequestDTO);

    void deleteById(Long id);

}
