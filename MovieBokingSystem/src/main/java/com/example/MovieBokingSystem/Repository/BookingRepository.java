package com.example.MovieBokingSystem.Repository;

import com.example.MovieBokingSystem.Model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking,Long> {
}
