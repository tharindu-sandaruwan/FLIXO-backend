package com.example.flixo.repository;

import com.example.flixo.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie , Long> {
}
