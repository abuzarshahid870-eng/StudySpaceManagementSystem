package repository;

import model.Booking;
import java.util.*;
import java.util.stream.Collectors;

public class BookingRepository {
    private final Map<String, Booking> bookings = new HashMap<>();

    public void save(Booking booking) {
        bookings.put(booking.getBookingId(), booking);
    }

    public Optional<Booking> findById(String id) {
        return Optional.ofNullable(bookings.get(id));
    }

    public List<Booking> findAll() {
        return new ArrayList<>(bookings.values());
    }

    public List<Booking> findByUserId(String userId) {
        return bookings.values().stream()
                       .filter(b -> b.getUser().getUserId().equals(userId))
                       .collect(Collectors.toList());
    }

    public List<Booking> findBySpaceId(String spaceId) {
        return bookings.values().stream()
                       .filter(b -> b.getSpace().getSpaceId().equals(spaceId))
                       .collect(Collectors.toList());
    }
}
