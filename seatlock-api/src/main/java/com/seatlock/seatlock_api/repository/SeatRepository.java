package com.seatlock.seatlock_api.repository;

import com.seatlock.seatlock_api.model.Seat;

import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findByEventIdAndStatusAndPriceLessThanEqual(Long eventId, String status, BigDecimal maxPrice);

    Optional<Seat> findByEventIdAndSeatCode(Long eventId, String seatCode);
}
