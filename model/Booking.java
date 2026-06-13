package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Booking {
    public enum Status { PENDING, CONFIRMED, CANCELLED, COMPLETED }

    private String      bookingId;
    private User        user;
    private StudySpace  space;
    private TimeSlot    timeSlot;
    private Status      status;
    private LocalDateTime createdAt;
    private String      purpose;

    public Booking(String bookingId, User user, StudySpace space,
                   TimeSlot timeSlot, String purpose) {
        this.bookingId = bookingId;
        this.user      = user;
        this.space     = space;
        this.timeSlot  = timeSlot;
        this.purpose   = purpose;
        this.status    = Status.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    public void confirm()  { this.status = Status.CONFIRMED; }
    public void cancel()   { this.status = Status.CANCELLED; }
    public void complete() { this.status = Status.COMPLETED; }

    public String     getBookingId() { return bookingId; }
    public User       getUser()      { return user; }
    public StudySpace getSpace()     { return space; }
    public TimeSlot   getTimeSlot()  { return timeSlot; }
    public Status     getStatus()    { return status; }
    public String     getPurpose()   { return purpose; }

    @Override
    public String toString() {
        return "Booking #" + bookingId +
               "\n  User   : " + user.getName() +
               "\n  Space  : " + space.getName() +
               "\n  Slot   : " + timeSlot +
               "\n  Purpose: " + purpose +
               "\n  Status : " + status +
               "\n  Created: " + createdAt.format(
                   DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }
}
