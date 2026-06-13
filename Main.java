import model.*;
import repository.*;
import service.*;
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        // --- Wire up repositories and services ---
        UserRepository    userRepo    = new UserRepository();
        SpaceRepository   spaceRepo   = new SpaceRepository();
        BookingRepository bookingRepo = new BookingRepository();

        UserService    userService    = new UserService(userRepo);
        SpaceService   spaceService   = new SpaceService(spaceRepo);
        BookingService bookingService = new BookingService(bookingRepo, spaceRepo);

        System.out.println("========================================");
        System.out.println("   Study-Space Management System        ");
        System.out.println("========================================\n");

        // --- Register users ---
        Student alice = new Student("U001", "Alice Khan",
                "alice@uni.edu", "pass123", "S2024001", "Computer Science");
        Student bob   = new Student("U002", "Bob Ahmed",
                "bob@uni.edu",   "pass456", "S2024002", "Electrical Engineering");
        Admin   admin = new Admin("A001", "Admin Sara",
                "sara@uni.edu",  "adminpass", "ADM-XYZ");

        userService.registerUser(alice);
        userService.registerUser(bob);
        userService.registerUser(admin);
        userService.displayAllUsers();

        // --- Add study spaces ---
        Room room1 = new Room("SP001", "Library Room A", 6, "Block A - Floor 1",
                Room.RoomType.GROUP, true, true);
        Room room2 = new Room("SP002", "Silent Study Zone", 1, "Block B - Floor 2",
                Room.RoomType.SILENT_ZONE, false, false);
        Room room3 = new Room("SP003", "Computer Lab 1", 20, "Block C - Floor 0",
                Room.RoomType.COMPUTER_LAB, true, false);

        spaceService.addSpace(room1);
        spaceService.addSpace(room2);
        spaceService.addSpace(room3);
        spaceService.displayAllSpaces();

        // --- Make bookings ---
        System.out.println("\n--- Making Bookings ---");

        TimeSlot slot1 = new TimeSlot(
                LocalDateTime.of(2025, 6, 20, 9, 0),
                LocalDateTime.of(2025, 6, 20, 11, 0));

        TimeSlot slot2 = new TimeSlot(
                LocalDateTime.of(2025, 6, 20, 13, 0),
                LocalDateTime.of(2025, 6, 20, 15, 0));

        TimeSlot conflictSlot = new TimeSlot(
                LocalDateTime.of(2025, 6, 20, 10, 0),
                LocalDateTime.of(2025, 6, 20, 12, 0));

        Booking b1 = bookingService.createBooking(alice, "SP001", slot1, "Group Project Meeting");
        Booking b2 = bookingService.createBooking(bob,   "SP002", slot2, "Exam Revision");

        // --- Demonstrate conflict detection ---
        System.out.println("\n--- Conflict Detection ---");
        try {
            bookingService.createBooking(bob, "SP001", conflictSlot, "Overlap Test");
        } catch (exception.BookingException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // --- View Alice's bookings ---
        System.out.println("\n--- Alice's Bookings ---");
        bookingService.displayBookingsForUser("U001");

        // --- Cancel a booking ---
        System.out.println("\n--- Cancelling Booking ---");
        bookingService.cancelBooking(b1.getBookingId(), alice);

        // --- Unauthorized cancel attempt ---
        System.out.println("\n--- Unauthorized Cancel Attempt ---");
        try {
            bookingService.cancelBooking(b2.getBookingId(), alice);
        } catch (exception.BookingException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // --- Admin cancels anyone's booking ---
        System.out.println("\n--- Admin Cancels Bob's Booking ---");
        bookingService.cancelBooking(b2.getBookingId(), admin);

        // --- Final all-bookings view ---
        System.out.println("\n--- All Bookings ---");
        bookingService.getAllBookings()
                      .forEach(b -> System.out.println(b + "\n" + "-".repeat(40)));

        System.out.println("\nSystem demo complete.");
    }
}
