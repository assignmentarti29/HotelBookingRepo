package com.hotelbooking.service;

import com.hotelbooking.model.BookingModel;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public void notifySupportTeam(BookingModel booking) {
        // Placeholder for real notification logic
        System.out.println("Notify support about booking id=" + booking.getId() + ", hotel=" + booking.getHotelId());
    }
}
