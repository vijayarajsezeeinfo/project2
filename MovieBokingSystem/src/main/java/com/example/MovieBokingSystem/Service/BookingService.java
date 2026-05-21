package com.example.MovieBokingSystem.Service;

import com.example.MovieBokingSystem.Model.Booking;
import com.example.MovieBokingSystem.Model.Movie;
import com.example.MovieBokingSystem.Model.Seat;
import com.example.MovieBokingSystem.Model.Theater;
import com.example.MovieBokingSystem.Repository.BookingRepository;
import com.example.MovieBokingSystem.Repository.MovieRepository;
import com.example.MovieBokingSystem.Repository.SeatRepository;
import com.example.MovieBokingSystem.Repository.TheaterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {
    @Autowired TheaterRepository theaterRepository;
    @Autowired MovieRepository movieRepository;
    @Autowired SeatRepository seatRepository;
    @Autowired BookingRepository bookingRepository;

    public Booking bookTicket(Long theaterId, Long movieId, List<String> seatNumbers){
        Theater theater=theaterRepository.findById(theaterId).orElseThrow();
        Movie movie=movieRepository.findById(movieId).orElseThrow();
        List<Seat> allSeats=seatRepository.findByTheaterAndMovie(theater,movie);

        List<Seat> selectedSeats=new ArrayList<>();
        for(String seatNum:seatNumbers){
            Seat seat=allSeats.stream()
                    .filter(s->s.getSeatNumber().equals(seatNum))
                    .findFirst()
                    .orElseThrow(()->new RuntimeException("Seat No "+seatNum+" not found"));

            if(seat.isBooked()){
                throw new RuntimeException("Seat No "+seatNum+" is already booked");
            }

            seat.setBooked(true);
            selectedSeats.add(seat);
        }
        Booking booking=new Booking();
        booking.setTheater(theater);
        booking.setMovie(movie);
        booking.setSeats(selectedSeats);
        booking.setBookedDateTime(LocalDateTime.now());

        seatRepository.saveAll(selectedSeats);  //save seats data in db
        return bookingRepository.save(booking); //save booking data in booking repo
    }                                           //returns booking

}
