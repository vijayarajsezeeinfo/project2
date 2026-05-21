package com.example.MovieBokingSystem.Repository;

import com.example.MovieBokingSystem.Model.Theater;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TheaterRepository extends JpaRepository<Theater,Long> {
    Theater findByName(String name);
}
