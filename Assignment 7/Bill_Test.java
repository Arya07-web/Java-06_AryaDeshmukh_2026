/*-Write a program to calculate an electricity bill using Object-Oriented Programming.
  Create a class named Bill that:
                   - Has a constructor which accepts the number of electricity units consumed.
				   - Calculates the total bill amount based on the following slab rates:
							- ₹3 per unit for the first 100 units
							- ₹5 per unit for the next 100 units (101–200)
							- ₹10 per unit for units above 200

 -The class should also have a method named display() to print:
		- Units consumed
		- Total bill amount

 -In the main program:
 -Create at least three objects of the Bill class with different unit values (e.g., 80, 150, 250).
 -Call the display() method for each object. */


class Bill{
    int units;
    int total_bill;

    Bill(int u){
        units = u;

        if(units <= 100)
            total_bill = 3 * units;
        else if(units<=200)
            total_bill = ( 3 * 100) + ((units - 100)*5);
        else
            total_bill = (3 * 100) + (5 *100) + ((units - 200) * 10);

    }

    void display(){
        System.out.println("Units consumed : "+units);
        System.out.println("Total bill amount : "+total_bill);
    }
}


public class Bill_Test{
    public static void main(String[]args){
        Bill b1 = new Bill(80);
        Bill b2 = new Bill(150);
        Bill b3 = new Bill(250);

        b1.display();
        b2.display();
        b3.display();
    }
}