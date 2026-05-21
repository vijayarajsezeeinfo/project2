package com.example.MovieBokingSystem.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Seat {
    @Id
    @GeneratedValue
    private Long id;
    private String seatNumber;
    private boolean booked;
    @ManyToOne
    @JoinColumn(name = "theater_id")
    private Theater theater;
    @ManyToOne
    @JoinColumn(name = "movie_id")
    private Movie movie;
}
