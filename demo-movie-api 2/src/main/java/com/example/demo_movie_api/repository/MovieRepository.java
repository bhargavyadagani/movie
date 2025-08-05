package com.example.demo_movie_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo_movie_api.model.Movie;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

}
