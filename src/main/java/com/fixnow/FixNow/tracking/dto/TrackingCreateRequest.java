package com.fixnow.FixNow.tracking.dto;

public class TrackingCreateRequest {

    private Long bookingId;

    public TrackingCreateRequest() {
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }
}