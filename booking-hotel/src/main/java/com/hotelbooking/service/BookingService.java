package com.hotelbooking.service;

import com.hotelbooking.model.BookingModel;
import com.hotelbooking.repository.BookingRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository repo;
    private final NotificationService notificationService;

    // constructor injection ensures repo is not null
    public BookingService(BookingRepository repo, NotificationService notificationService) {
        this.repo = repo;
        this.notificationService = notificationService;
    }

    public List<BookingModel> getBookings(String hotelId, LocalDate start, LocalDate end) {
        if (start != null && end != null) {
            return repo.findOverlapping(hotelId, start, end);
        }
        return repo.findByHotelId(hotelId);
    }

    public BookingModel createBooking(BookingModel booking) {
        // validate hotelId is present
        if (booking.getHotelId() == null || booking.getHotelId().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "hotelId is required");
        }

        // conflict detection: check overlapping bookings
        List<BookingModel> conflicts = repo.findOverlapping(
                booking.getHotelId(), booking.getStartDate(), booking.getEndDate());

        if (!conflicts.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Booking conflict: dates overlap existing booking");
        }

        BookingModel saved = repo.save(booking);
        notificationService.notifySupportTeam(saved);
        return saved;
    }
}
