import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;
import java.text.SimpleDateFormat;

public class Main {

    // === Nested Reservation Class ===
    static class Reservation {
        String guestName;
        Date checkIn;
        Date checkOut;

        public Reservation(String guestName, Date checkIn, Date checkOut) {
            this.guestName = guestName;
            this.checkIn = checkIn;
            this.checkOut = checkOut;
        }
    }

    // === Nested Room Class ===
    static class Room {
        int roomNumber;
        String roomType;
        boolean isAvailable;
        Reservation reservation;

        public Room(int roomNumber, String roomType) {
            this.roomNumber = roomNumber;
            this.roomType = roomType;
            this.isAvailable = true;
            this.reservation = null;
        }

        public void book(String guestName, Date checkIn, Date checkOut) {
            if (this.isAvailable) {
                this.reservation = new Reservation(guestName, checkIn, checkOut);
                this.isAvailable = false;
                System.out.println("Room " + roomNumber + " has been booked for " + guestName + ".");
            } else {
                System.out.println("Room " + roomNumber + " is already booked.");
            }
        }

        public void cancelBooking() {
            if (this.reservation != null) {
                System.out.println("Booking for room " + roomNumber + " has been cancelled.");
                this.reservation = null;
                this.isAvailable = true;
            } else {
                System.out.println("Room " + roomNumber + " has no active reservation.");
            }
        }

        public void showDetails() {
            String status = isAvailable ? "Available" : "Booked";
            String reservationDetails = (reservation == null)
                    ? "No reservation"
                    : "Guest: " + reservation.guestName + ", Check-in: " + reservation.checkIn + ", Check-out: " + reservation.checkOut;
            System.out.println("Room " + roomNumber + " (" + roomType + ") - " + status);
            System.out.println("  " + reservationDetails);
        }
    }

    // === Hotel Room List ===
    static ArrayList<Room> rooms = new ArrayList<>();

    // === Initialize Hotel Rooms ===
    public static void initializeHotel(int numberOfRooms) {
        for (int i = 1; i <= numberOfRooms; i++) {
            rooms.add(new Room(i, "Standard"));
        }
    }

    // === Show Available Rooms ===
    public static void showAvailableRooms() {
        System.out.println("Available Rooms:");
        for (Room room : rooms) {
            if (room.isAvailable) {
                room.showDetails();
            }
        }
    }

    // === Book a Room ===
    public static void bookRoom(int roomNumber, String guestName, Date checkIn, Date checkOut) {
        Room room = getRoomByNumber(roomNumber);
        if (room != null) {
            room.book(guestName, checkIn, checkOut);
        }
    }

    // === Cancel a Booking ===
    public static void cancelRoom(int roomNumber) {
        Room room = getRoomByNumber(roomNumber);
        if (room != null) {
            room.cancelBooking();
        }
    }

    // === Show All Reservations ===
    public static void showAllReservations() {
        System.out.println("All Reservations:");
        for (Room room : rooms) {
            room.showDetails();
        }
    }

    // === Find Room By Number ===
    public static Room getRoomByNumber(int roomNumber) {
        for (Room room : rooms) {
            if (room.roomNumber == roomNumber) {
                return room;
            }
        }
        System.out.println("Room " + roomNumber + " not found.");
        return null;
    }

    // === Main Method (User Interface) ===
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        initializeHotel(5); // 5 rooms for demo

        while (true) {
            System.out.println("\n--- Hotel Reservation System ---");
            System.out.println("1. Show Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel a Reservation");
            System.out.println("4. Show All Reservations");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    showAvailableRooms();
                    break;

                case "2":
                    try {
                        System.out.print("Enter room number to book: ");
                        int roomNumber = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter guest name: ");
                        String guestName = scanner.nextLine();
                        System.out.print("Enter check-in date (YYYY-MM-DD): ");
                        Date checkIn = sdf.parse(scanner.nextLine());
                        System.out.print("Enter check-out date (YYYY-MM-DD): ");
                        Date checkOut = sdf.parse(scanner.nextLine());

                        bookRoom(roomNumber, guestName, checkIn, checkOut);
                    } catch (Exception e) {
                        System.out.println("Error: Invalid input. Please try again.");
                    }
                    break;

                case "3":
                    try {
                        System.out.print("Enter room number to cancel: ");
                        int cancelNumber = Integer.parseInt(scanner.nextLine());
                        cancelRoom(cancelNumber);
                    } catch (Exception e) {
                        System.out.println("Invalid input.");
                    }
                    break;

                case "4":
                    showAllReservations();
                    break;

                case "5":
                    System.out.println("Thank you for using the Hotel Reservation System!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
