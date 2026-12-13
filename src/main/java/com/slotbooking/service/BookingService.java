
package com.slotbooking.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.slotbooking.exception.ApiException;
import com.slotbooking.model.Booking;
import com.slotbooking.model.Slot;
import com.slotbooking.repository.BookingRepository;
import com.slotbooking.repository.SlotRepository;

@Service
public class BookingService {

    private final BookingRepository bookings;
    private final SlotRepository slots;

    public BookingService(BookingRepository bookings, SlotRepository slots) {
        this.bookings = bookings;
        this.slots = slots;
    }

    public Booking book(String slotId, String userId) {
        Slot requested = slots.findById(slotId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Slot not found"));

        if (!requested.isActive() || !requested.getStartTime().isAfter(LocalDateTime.now()))
            throw new ApiException(HttpStatus.CONFLICT, "Slot is not available");

        if (bookings.existsBySlotIdAndStatus(slotId, "CONFIRMED"))
            throw new ApiException(HttpStatus.CONFLICT, "Slot is already booked");

        List<Booking> mine = bookings.findByUserIdOrderByBookedAtDesc(userId);

        for (Booking b : mine) {
            if (!"CONFIRMED".equals(b.getStatus())) continue;

            slots.findById(b.getSlotId()).ifPresent(existing -> {
                if (requested.getStartTime().isBefore(existing.getEndTime())
                        && requested.getEndTime().isAfter(existing.getStartTime())) {
                    throw new ApiException(HttpStatus.CONFLICT,
                            "This booking overlaps with one of your existing bookings");
                }
            });
        }

        return bookings.save(new Booking(slotId, userId));
    }

    public List<Booking> mine(String userId) {
        return bookings.findByUserIdOrderByBookedAtDesc(userId);
    }

    // MANAGER: View all bookings
    public List<Booking> allBookings() {
        return bookings.findAll();
    }

    public Booking cancel(String bookingId, String userId) {
        Booking b = bookings.findById(bookingId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Booking not found"));

        if (!b.getUserId().equals(userId))
            throw new ApiException(HttpStatus.FORBIDDEN, "You cannot cancel another user's booking");

        if (!"CONFIRMED".equals(b.getStatus()))
            throw new ApiException(HttpStatus.CONFLICT, "Booking is not active");

        b.setStatus("CANCELLED");
        return bookings.save(b);
    }
}
