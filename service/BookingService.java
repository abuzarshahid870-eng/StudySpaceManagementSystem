package service;

import exception.BookingException;
import exception.SpaceNotFoundException;
import model.*;
import repository.BookingRepository;
import repository.SpaceRepository;
import java.util.List;
import java.util.UUID;

public class BookingService {
    private final BookingRepository bookingRepo;
    private final SpaceRepository   spaceRepo;

    public BookingService(BookingRepository bookingRepo, SpaceRepository spaceRepo) {
        this.bookingRepo = bookingRepo;
        this.spaceRepo   = spaceRepo;
    }

    public Booking createBooking(User user, String spaceId,
                                 TimeSlot slot, String purpose) {
        StudySpace space = spaceRepo.findById(spaceId)
                .orElseThrow(() -> new SpaceNotFoundException(spaceId));

        if (!space.isAvailable())
            throw new BookingException("Space '" + space.getName() + "' is not available.");

        boolean conflict = bookingRepo.findBySpaceId(spaceId).stream()
                .filter(b -> b.getStatus() == Booking.Status.CONFIRMED
                          || b.getStatus() == Booking.Status.PENDING)
                .anyMatch(b -> b.getTimeSlot().overlaps(slot));

        if (conflict)
            throw new BookingException("Time slot conflicts with an existing booking.");

        String id = "BK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Booking booking = new Booking(id, user, space, slot, purpose);
        booking.confirm();
        bookingRepo.save(booking);

        System.out.println("Booking confirmed!\n" + booking);
        return booking;
    }

    public void cancelBooking(String bookingId, User requester) {
        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new BookingException("Booking not found: " + bookingId));

        boolean isOwner = booking.getUser().getUserId().equals(requester.getUserId());
        boolean isAdmin = requester.getRole().equals("Admin");

        if (!isOwner && !isAdmin)
            throw new BookingException("Permission denied: cannot cancel this booking.");

        if (booking.getStatus() == Booking.Status.CANCELLED)
            throw new BookingException("Booking is already cancelled.");

        booking.cancel();
        System.out.println("Booking cancelled: " + bookingId);
    }

    public void completeBooking(String bookingId) {
        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new BookingException("Booking not found: " + bookingId));
        booking.complete();
        System.out.println("Booking marked as completed: " + bookingId);
    }

    public List<Booking> getUserBookings(String userId) {
        return bookingRepo.findByUserId(userId);
    }

    public List<Booking> getAllBookings() { return bookingRepo.findAll(); }

    public void displayBookingsForUser(String userId) {
        List<Booking> list = getUserBookings(userId);
        if (list.isEmpty()) { System.out.println("No bookings found."); return; }
        System.out.println("\n===== Bookings =====");
        list.forEach(b -> System.out.println(b + "\n" + "-".repeat(40)));
    }
}
