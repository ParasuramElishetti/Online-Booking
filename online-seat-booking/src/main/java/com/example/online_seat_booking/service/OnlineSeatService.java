package com.example.online_seat_booking.service;
import com.example.online_seat_booking.entity.OnlineSeat;
import com.example.online_seat_booking.repository.OnlineSeatRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OnlineSeatService {

    private final OnlineSeatRepository repository;
    public OnlineSeatService(OnlineSeatRepository repository) {
        this.repository = repository;
    }

    // Book a seat
    public String bookSeat(int row, int col, String bookedBy) {
        Optional<OnlineSeat> seatOpt = repository.findByRowAndCol(row, col);
        if (seatOpt.isEmpty()) return "Seat does not exist!";
        OnlineSeat seat = seatOpt.get();
        if (seat.getBookedBy() != null) return "Seat already booked!";
        seat.setBookedBy(bookedBy);
        repository.save(seat);
        return "Seat booked successfully for " + bookedBy;
    }

    // Cancel a single booking
    public String cancelSeat(int row, int col) {
        Optional<OnlineSeat> seatOpt = repository.findByRowAndCol(row, col);
        if (seatOpt.isEmpty()) return "Seat does not exist!";
        OnlineSeat seat = seatOpt.get();
        if (seat.getBookedBy() == null) return "Seat is already empty!";
        seat.setBookedBy(null);
        repository.save(seat);
        return "Booking cancelled successfully";
    }

    // Reset all bookings
    public String resetAllSeats() {
        List<OnlineSeat> seats = repository.findAll();
        for (OnlineSeat seat : seats) {
            seat.setBookedBy(null);
        }
        repository.saveAll(seats);
        return "All bookings reset successfully";
    }

    // Check seat availability
    public String checkSeat(int row, int col) {
        Optional<OnlineSeat> seatOpt = repository.findByRowAndCol(row, col);
        if (seatOpt.isEmpty()) return "Seat does not exist!";
        OnlineSeat seat = seatOpt.get();
        return seat.getBookedBy() == null ? "Seat is empty" : "Seat is booked by " + seat.getBookedBy();
    }

    // Check if person booked a seat
    public String checkPerson(String bookedBy) {
        if (repository.existsByBookedBy(bookedBy)) return bookedBy + " has booked a seat";
        return bookedBy + " has not booked any seat";
    }

    // List all seats
    public List<OnlineSeat> getAllSeats() {
        return repository.findAll();
    }
}