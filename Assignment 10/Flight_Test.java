/*- Create a class Flight with the following details:
			- Data members:
				- flightNumber (String)
				- source (String)
				- destination (String)
				- seatsAvailable (int)

		- Requirements:
		- Define a parameterized constructor to initialize flight details.
		- Define a copy constructor that copies flight details from another object but allows you to change seatsAvailable (so that both flights don’t share the same seat count).
		- Define a method bookSeat(int seats) which reduces the available seats if booking is possible, otherwise prints "Not enough seats available".
		- Define a method display() to show the flight details.

	- In the main method:
		- Create a Flight object f1 using the parameterized constructor.
		- Book some seats on f1.
		- Create another object f2 using the copy constructor (copying f1) but with a different seat availability.
		- Book seats on f2.

	- Display both objects to show they are independent. */

class Flight{
    String flightNumber;
    String source;
    String destination;
    int seatsAvailable;

    Flight(String f , String s , String d , int seats){
        flightNumber = f;
        source = s;
        destination = d;
        seatsAvailable = seats;
    }

    Flight(Flight f1 , int seats){
         flightNumber = f1.flightNumber;
         source = f1.source;
         destination = f1.destination;
         seatsAvailable = seats;
    }

    void bookSeats(int seats){
        if(seats<= seatsAvailable){
            System.out.println("\n"+seats+" seats booked");
            seatsAvailable-=seats;
        }
        else{
            System.out.println("\nNot enough seats available");
        }
    }  
    
    void display(){
        System.out.println("Flight Number : "+flightNumber);
        System.out.println("Source : "+source);
        System.out.println("Destination : "+destination);
        System.out.println("Toatl seats available : "+seatsAvailable);
    }
}

public class Flight_Test{
    public static void main(String[]args){
        Flight f1 = new Flight("AB12345","Pune","Goa",10);
        Flight f2 = new Flight(f1,20);

        System.out.println("Displaying flight details created using parameterized constructor before booking seats : ");
        f1.display();

        System.out.println("\nDisplaying flight details created using copy constructor before booking seats : ");
        f2.display();

        System.out.println("\nTrying to book 5 seats on f1 object");
        f1.bookSeats(5);
        System.out.println("\nTrying to book 15 seats on f2 object");
        f2.bookSeats(15);

        System.out.println("\nDisplaying flight details created using parameterized constructor after booking seats : ");
        f1.display();

        System.out.println("\nDisplaying flight details created using copy constructor after booking seats : ");
        f2.display();

        System.out.println("\nTrying to book 10 seats on f1 object");
        f1.bookSeats(10);
    }
}