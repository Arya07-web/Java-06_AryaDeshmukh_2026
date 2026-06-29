/*Static Counter with Conditional Logic

Problem:
	- Create a TicketBooking class:
	- Each booking should have a unique booking ID (auto-generated using a static variable).
	- Booking IDs should start from 1001 but skip any number divisible by 5.
	- Write a program to create 10 bookings and print their IDs.

Key points tested:
	- Static counter logic.
	- Conditional incrementing.
	- Real-world mapping (ID generation).
*/

class TicketBooking {
    private int bookingId;                     
    private static int nextId = 1001;          

    public TicketBooking() {
        
        while (nextId % 5 == 0) {
            nextId++;
        }
        bookingId = nextId;
        nextId++;
    }

    public int getBookingId() {
        return bookingId;
    }
}


public class TicketTest {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            TicketBooking booking = new TicketBooking();
            System.out.println("Booking " + i + " ID: " + booking.getBookingId());
        }
    }
}
