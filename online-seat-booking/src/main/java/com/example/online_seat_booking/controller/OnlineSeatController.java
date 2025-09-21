package com.example.online_seat_booking.controller;

import com.example.online_seat_booking.entity.OnlineSeat;
import com.example.online_seat_booking.service.OnlineSeatService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bus")
public class OnlineSeatController {

    private final OnlineSeatService service;

    public OnlineSeatController(OnlineSeatService service) {
        this.service = service;
    }

    // Book seat
    @PostMapping("/book")
    public ResponseEntity<String> bookSeat(@RequestParam int row,
                                           @RequestParam int col,
                                           @RequestParam String name) {
        String result = service.bookSeat(row, col, name);
        if (result.contains("successfully")) {
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        } else if (result.contains("already booked")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(result);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
        }
    }

    // Cancel booking
    @PutMapping("/cancel")
    public ResponseEntity<String> cancelSeat(@RequestParam int row, @RequestParam int col) {
        String result = service.cancelSeat(row, col);
        if (result.contains("successfully")) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
        }
    }

    // Reset all bookings
    @PutMapping("/reset")
    public ResponseEntity<String> resetAllSeats() {
        String result = service.resetAllSeats();
        return ResponseEntity.ok(result);
    }

    // Check a specific seat
    @GetMapping("/check-seat")
    public ResponseEntity<String> checkSeat(@RequestParam int row, @RequestParam int col) {
        String result = service.checkSeat(row, col);
        if (result.contains("does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
        } else {
            return ResponseEntity.ok(result);
        }
    }

    // Check if person booked
    @GetMapping("/check-person")
    public ResponseEntity<String> checkPerson(@RequestParam String name) {
        String result = service.checkPerson(name);
        return ResponseEntity.ok(result);
    }

    // List all seats
    @GetMapping("/seats")
    public ResponseEntity<List<OnlineSeat>> getAllSeats() {
        List<OnlineSeat> seats = service.getAllSeats();
        return ResponseEntity.ok(seats);
    }
}