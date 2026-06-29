/*-Create a class named Circle with one instance variable: radius, of type double. 
-Create a method area() that prints the area of the circle, 
-Create another method displayRadius(),that prints the radius of the circle.

-In a separate class named CircleDemo, write the main method. Within this method:
-Instantiate two objects of type Circle.
-Assign the following value to circle1: radius = 7.0.
-Assign the following value to circle2: radius = 3.5.
-Call the area() and displayRadius() methods on both circle1 and circle2.
- display the one with the largest area.
*/

class Circle {
    double radius;

    
    double area() {
        double a = 3.14 * radius * radius;
        System.out.println("Area = " + a);
        return a;
    }

    
    void displayRadius() {
        System.out.println("Radius = " + radius);
    }
}

class CircleDemo {
    public static void main(String args[]) {

        
        Circle circle1 = new Circle();
        circle1.radius = 7.0;

        
        Circle circle2 = new Circle();
        circle2.radius = 3.5;

        System.out.println("Circle 1:");
        circle1.displayRadius();
        double a1 = circle1.area();

        System.out.println("\nCircle 2:");
        circle2.displayRadius();
        double a2 = circle2.area();

        
        if (a1 > a2)
            System.out.println("\nCircle 1 has the largest area.");
        else
            System.out.println("\nCircle 2 has the largest area.");
    }
}
