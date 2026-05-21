package com.example.MovieBokingSystem.Repository;

import com.example.MovieBokingSystem.Model.Movie;
import com.example.MovieBokingSystem.Model.Seat;
import com.example.MovieBokingSystem.Model.Theater;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeatRepository extends JpaRepository<Seat,Long> {
    List<Seat> findByTheaterAndMovie(Theater theater, Movie movie);
}
