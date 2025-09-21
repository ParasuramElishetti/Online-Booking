package com.example.online_seat_booking.repository;

import com.example.online_seat_booking.entity.OnlineSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface OnlineSeatRepository extends JpaRepository<OnlineSeat, Long> {
    Optional<OnlineSeat> findByRowAndCol(int row, int col);
    boolean existsByBookedBy(String name);
}
