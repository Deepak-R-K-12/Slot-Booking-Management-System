
package com.slotbooking.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.slotbooking.model.Booking;
import com.slotbooking.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping("/{slotId}")
    public Booking book(@PathVariable String slotId, Principal p) {
        return service.book(slotId, userId(p));
    }

    @GetMapping("/my")
    public List<Booking> mine(Principal p) {
        return service.mine(userId(p));
    }

    // MANAGER: View all bookings
    @GetMapping
    @PreAuthorize("hasRole('MANAGER')")
    public List<Booking> allBookings() {
        return service.allBookings();
    }

    @PatchMapping("/{bookingId}/cancel")
    public Booking cancel(@PathVariable String bookingId, Principal p) {
        return service.cancel(bookingId, userId(p));
    }

    private String userId(Principal p) {
        return p.getName();
    }
}
