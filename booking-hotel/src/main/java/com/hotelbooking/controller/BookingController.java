package com.hotelbooking.controller;

import com.hotelbooking.model.BookingModel;
import com.hotelbooking.service.BookingService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/hotels/{hotelId}/bookings")
public class BookingController {

    private final BookingService service;

    // constructor injection
    public BookingController(BookingService service) {
        this.service = service;
    }

    @GetMapping
    public List<BookingModel> getBookings(
            @PathVariable String hotelId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {

        return service.getBookings(hotelId, start, end);
    }

    @PostMapping
    public ResponseEntity<BookingModel> createBooking(
            @PathVariable String hotelId,
            @RequestBody BookingModel booking) {

        booking.setHotelId(hotelId);
        BookingModel saved = service.createBooking(booking);
        return ResponseEntity.status(201).body(saved);
    }
}
