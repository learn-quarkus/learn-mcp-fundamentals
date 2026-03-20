package org.acme.tools;

import java.util.logging.Logger;

import dev.langchain4j.agent.tool.Tool;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class BookingTools {
    Logger logger = Logger.getLogger(BookingTools.class.getName());

    @Tool("Cancel a booking")

    public void cancelBooking(String bookingId) {
        // Implementation to cancel the booking with the given bookingId
        logger.info("***************Cancelled booking with ID: " + bookingId);
    }

    @Tool("Get booking details")
    public String getBookingDetails(String bookingId) {
        // Implementation to retrieve booking details for the given bookingId
        logger.info("***************Retrieving details for booking ID: " + bookingId);
        return "Details for booking ID " + bookingId + ": [Sample Booking Details]"; 
    }

    @Tool("List all bookings")
    public String listAllBookings() {
        // Implementation to list all bookings
        logger.info("***************Listing all bookings");
        return "List of all bookings: [Sample Booking List]";
    }

}
