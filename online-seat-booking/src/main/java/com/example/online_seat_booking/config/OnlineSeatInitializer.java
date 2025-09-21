package com.example.online_seat_booking.config;

import com.example.online_seat_booking.entity.OnlineSeat;
import com.example.online_seat_booking.repository.OnlineSeatRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class OnlineSeatInitializer implements CommandLineRunner {

    private final OnlineSeatRepository repository;

    public OnlineSeatInitializer(OnlineSeatRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Only initialize if database is empty
        if (repository.count() == 0) {
            for (int row = 1; row <= 4; row++) {
                for (int col = 1; col <= 10; col++) {
                    OnlineSeat seat = new OnlineSeat();
                    seat.setRow(row);
                    seat.setCol(col);
                    seat.setBookedBy(null);
                    repository.save(seat);
                }
            }
        }
    }
}
