package com.cinebook.repository;

import com.cinebook.model.TicketDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketDetailsRepository extends JpaRepository<TicketDetails, Long> {
    TicketDetails findByBookingRequestId(Long bookingRequestId);
}
