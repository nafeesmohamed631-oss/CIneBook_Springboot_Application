package com.cinebook.service;

import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cinebook.model.Booking;
import com.cinebook.repository.BookingRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    public Booking createBooking(Booking booking) {
        String barcode = String.valueOf(new Random().nextInt(900000000) + 1000000000L);
        booking.setBarcode(barcode);
        return bookingRepository.save(booking);
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }

    public List<Booking> getBookingsByUsername(String username) {
        return bookingRepository.findByUsername(username);
    }

    public Booking confirmPayment(Long bookingId, int paidAmount) {
        Booking booking = bookingRepository.findById(bookingId).orElse(null);
        if (booking != null) {
            booking.setPaidAmount(paidAmount);
            if (paidAmount == booking.getTotalAmount()) {
                booking.setStatus("CONFIRMED");
            } else {
                booking.setStatus("PENDING");
            }
            return bookingRepository.save(booking);
        }
        return null;
    }
}
