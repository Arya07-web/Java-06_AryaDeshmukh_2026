/*- Create a class Laptop with data members: brand, ramSize, and processor.
	- Define a parameterized constructor to initialize the values.
	- Define a method showSpecs() to display laptop specifications.

In the main method, 
	- create at least two Laptop objects with different values
	using the parameterized constructor and display their details.
*/

class Laptop{
    String brand;
    int ramSize;
    String processor;

    Laptop(String b , int r, String p){
        brand = b;
        ramSize = r;
        processor = p;
    }

    void showSpecs(){
        System.out.println("Brand : "+brand);
        System.out.println("Ram size : "+ramSize+"GB");
        System.out.println("Processor : "+processor);
    }
}

public class Laptop_Test{
    public static void main(String[]args){
        Laptop l1 = new Laptop("Dell" , 8 , "Intel Core i5 13th Gen");
        Laptop l2 = new Laptop("HP" , 16 , "AMD Ryzen 7");

        System.out.println("Displaying object 1 details : ");
        l1.showSpecs();

        System.out.println("\nDisplaying object 2 details : ");
        l2.showSpecs();
    }
}