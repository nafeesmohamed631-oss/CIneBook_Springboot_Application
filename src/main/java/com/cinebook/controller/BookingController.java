package com.cinebook.controller;

import com.cinebook.model.BookingRequest;
import com.cinebook.model.TicketDetails;
import com.cinebook.model.Notification;
import com.cinebook.repository.BookingRequestRepository;
import com.cinebook.repository.TicketDetailsRepository;
import com.cinebook.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    @Autowired
    private BookingRequestRepository bookingRequestRepository;

    @Autowired
    private TicketDetailsRepository ticketDetailsRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    // Fetch occupied seats for a specific movie and date
    @GetMapping("/seats")
    public ResponseEntity<List<String>> getOccupiedSeats(@RequestParam String movieName, @RequestParam String date) {
        List<BookingRequest> requests = bookingRequestRepository.findAll();
        List<String> occupiedSeats = new ArrayList<>();
        
        for (BookingRequest req : requests) {
            if ("ACCEPTED".equalsIgnoreCase(req.getStatus()) &&
                req.getMovieName().equalsIgnoreCase(movieName) &&
                req.getBookingDate().equals(date) && req.getSeats() != null) {
                
                String[] seatsArray = req.getSeats().split(",");
                for (String s : seatsArray) {
                    occupiedSeats.add(s.trim());
                }
            }
        }
        return ResponseEntity.ok(occupiedSeats);
    }

    // USER: Submit a booking request
    @PostMapping("/request")
    public ResponseEntity<?> createBookingRequest(@RequestBody BookingRequest request) {
        try {
            request.setStatus("PENDING");
            BookingRequest savedRequest = bookingRequestRepository.save(request);
            return ResponseEntity.ok(Map.of("success", true, "message", "Payment Successful! Request submitted to admin.", "booking", savedRequest));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Error submitting request: " + e.getMessage()));
        }
    }

    // USER: View all their booking requests
    @GetMapping("/user/{username}")
    public ResponseEntity<List<BookingRequest>> getUserBookings(@PathVariable String username) {
        List<BookingRequest> requests = bookingRequestRepository.findByUsername(username);
        return ResponseEntity.ok(requests);
    }

    // USER: View ticket for an accepted request
    @GetMapping("/ticket/{bookingRequestId}")
    public ResponseEntity<?> getTicketDetails(@PathVariable Long bookingRequestId) {
        TicketDetails ticket = ticketDetailsRepository.findByBookingRequestId(bookingRequestId);
        if (ticket != null) {
            return ResponseEntity.ok(Map.of("success", true, "ticket", ticket));
        }
        return ResponseEntity.notFound().build();
    }

    // ADMIN: View all booking requests
    @GetMapping("/all")
    public ResponseEntity<List<BookingRequest>> getAllBookings() {
        return ResponseEntity.ok(bookingRequestRepository.findAll());
    }

    // ADMIN: Accept or Reject a booking request
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateBookingStatus(@PathVariable Long id, @RequestBody Map<String, String> payload) {
        Optional<BookingRequest> optRequest = bookingRequestRepository.findById(id);
        if (optRequest.isPresent()) {
            BookingRequest request = optRequest.get();
            String newStatus = payload.get("status");
            request.setStatus(newStatus);
            bookingRequestRepository.save(request);

            if ("ACCEPTED".equalsIgnoreCase(newStatus)) {
                // Generate Ticket Details
                TicketDetails ticket = new TicketDetails();
                ticket.setBookingRequestId(request.getId());
                ticket.setMovieName(request.getMovieName());
                ticket.setDate(request.getBookingDate());
                ticket.setSeats(request.getSeats());
                ticket.setTotalAmount(request.getTotalAmount());
                ticket.setBarcode(UUID.randomUUID().toString().substring(0, 10).toUpperCase());
                ticketDetailsRepository.save(ticket);
                
                return ResponseEntity.ok(Map.of("success", true, "message", "Request Accepted and Ticket Generated."));
            } else if ("REJECTED".equalsIgnoreCase(newStatus)) {
                return ResponseEntity.ok(Map.of("success", true, "message", "Request Rejected."));
            }
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Invalid status."));
        }
        return ResponseEntity.notFound().build();
    }

    // ADMIN: Edit a booking request (change date or seats)
    @PutMapping("/{id}/edit")
    public ResponseEntity<?> editBooking(@PathVariable Long id, @RequestBody Map<String, String> payload) {
        Optional<BookingRequest> optRequest = bookingRequestRepository.findById(id);
        if (optRequest.isPresent()) {
            BookingRequest request = optRequest.get();
            String oldDate = request.getBookingDate();
            String oldSeats = request.getSeats();
            
            String newDate = payload.get("date");
            String newSeats = payload.get("seats");
            
            boolean changed = false;
            if (newDate != null && !newDate.equals(oldDate)) {
                request.setBookingDate(newDate);
                changed = true;
            }
            if (newSeats != null && !newSeats.equals(oldSeats)) {
                request.setSeats(newSeats);
                changed = true;
            }

            if (changed) {
                bookingRequestRepository.save(request);

                // Update TicketDetails if it exists
                TicketDetails ticket = ticketDetailsRepository.findByBookingRequestId(request.getId());
                if (ticket != null) {
                    ticket.setDate(request.getBookingDate());
                    ticket.setSeats(request.getSeats());
                    ticketDetailsRepository.save(ticket);
                }

                // Generate Notification for User
                Notification notification = new Notification();
                notification.setUsername(request.getUsername());
                notification.setMessage("Admin updated your ticket for " + request.getMovieName() + ". New Date: " + request.getBookingDate() + ", New Seats: " + request.getSeats() + ".");
                notificationRepository.save(notification);

                return ResponseEntity.ok(Map.of("success", true, "message", "Booking updated and user notified."));
            }
            return ResponseEntity.ok(Map.of("success", true, "message", "No changes made."));
        }
        return ResponseEntity.notFound().build();
    }
}
