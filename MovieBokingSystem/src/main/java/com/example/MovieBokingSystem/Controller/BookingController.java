package com.example.MovieBokingSystem.Controller;

import com.example.MovieBokingSystem.Model.Booking;
import com.example.MovieBokingSystem.Service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BookingController {
    @Autowired
    BookingService bookingService;

    @PostMapping("/book")
    public ResponseEntity<?> bookTicket(@RequestParam Long theaterId,@RequestParam Long movieId,@RequestParam List<String> seatNumbers){
        try{
            Booking booking=bookingService.bookTicket(theaterId,movieId,seatNumbers);
            return ResponseEntity.ok(booking);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

    }
}
