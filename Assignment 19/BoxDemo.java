/*Design a Java program to demonstrate how to define class with properties,
and compute the values with those properties. 

-Create a class "BOX" which has 3 variables of type double : 
    -Width
    -Height
    -depth

In a seperate class named "BoxDemo" write main() method, 
in this method: 
   
   -Create an object of type BOX. 
   -Assign following values to that instance variable of BOX object 
        -Width = 10.00,
        -Height = 20.00,
        -depth = 50.00.
    -Compute and display the volume of the box.
	
-Further more: 	
-Create two different objects box1 and box2 of type BOX, 
-Assign different values to instance variables and calculate volume of box for these two different objects. */

class BOX {
    double width;
    double height;
    double depth;

    
    double volume() {
        return width * height * depth;
    }
}

public class BoxDemo {
    public static void main(String args[]) {
        
        
        BOX box = new BOX();
        box.width = 10.00;
        box.height = 20.00;
        box.depth = 50.00;

        System.out.println("Volume of box = " + box.volume());

        
        BOX box1 = new BOX();
        box1.width = 5.0;
        box1.height = 10.0;
        box1.depth = 15.0;

        System.out.println("Volume of box1 = " + box1.volume());

        
        BOX box2 = new BOX();
        box2.width = 8.0;
        box2.height = 12.0;
        box2.depth = 6.0;

        System.out.println("Volume of box2 = " + box2.volume());
    }
}