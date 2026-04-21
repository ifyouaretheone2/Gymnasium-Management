package com.gym.stadium.model;

public class Booking {
    private Long id;
    private Long venueId;
    private Long memberId;
    private String bookingDate;
    private String timeSlot;
    private String status;

    public Booking() {}

    public Booking(Long id, Long venueId, Long memberId, String bookingDate, String timeSlot, String status) {
        this.id = id;
        this.venueId = venueId;
        this.memberId = memberId;
        this.bookingDate = bookingDate;
        this.timeSlot = timeSlot;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getVenueId() { return venueId; }
    public void setVenueId(Long venueId) { this.venueId = venueId; }
    public Long getMemberId() { return memberId; }
    public void setMemberId(Long memberId) { this.memberId = memberId; }
    public String getBookingDate() { return bookingDate; }
    public void setBookingDate(String bookingDate) { this.bookingDate = bookingDate; }
    public String getTimeSlot() { return timeSlot; }
    public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
