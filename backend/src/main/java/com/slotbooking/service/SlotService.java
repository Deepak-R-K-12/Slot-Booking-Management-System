package com.slotbooking.service;

import java.time.LocalDateTime;
import java.util.List;

import com.slotbooking.dto.CreateSlotRequest;
import com.slotbooking.exception.ApiException;
import com.slotbooking.model.Slot;
import com.slotbooking.repository.BookingRepository;
import com.slotbooking.repository.SlotRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class SlotService {

    private final SlotRepository slots;

    private final BookingRepository bookings;

    public SlotService(SlotRepository slots, BookingRepository bookings) {
        this.slots = slots;
        this.bookings = bookings;
    }

    public synchronized Slot create(CreateSlotRequest r, String manager) {

        if (!r.endTime().isAfter(r.startTime())) {
            throw new ApiException(
                HttpStatus.BAD_REQUEST,
                "End time must be after start time"
            );
        }

        if (!r.startTime().isAfter(LocalDateTime.now())) {
            throw new ApiException(
                HttpStatus.BAD_REQUEST,
                "Slot must be in the future"
            );
        }

        // Check whether the new slot overlaps an existing slot
        boolean overlapping = slots
            .existsByStartTimeLessThanAndEndTimeGreaterThan(
                r.endTime(),
                r.startTime()
            );

        if (overlapping) {
            throw new ApiException(
                HttpStatus.CONFLICT,
                "Slot overlaps with an existing slot"
            );
        }

        return slots.save(
            new Slot(r.title(), r.startTime(), r.endTime(), manager)
        );
    }

    public List<Slot> available() {
        return slots.findByActiveTrueAndStartTimeAfterOrderByStartTime(
                LocalDateTime.now()
            ).stream()
            .filter(s -> !bookings.existsBySlotIdAndStatus(s.getId(), "CONFIRMED"))
            .toList();
    }

    // MANAGER: every slot, including blocked and booked ones
    public List<Slot> all() {
        return slots.findAll();
    }

    public Slot setActive(String id, boolean active) {
        Slot s = slots.findById(id)
            .orElseThrow(() -> new ApiException(
                HttpStatus.NOT_FOUND,
                "Slot not found"
            ));

        s.setActive(active);
        return slots.save(s);
    }
}