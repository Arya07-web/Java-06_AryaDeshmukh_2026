/*Write a program in Java in which 

-Create a class named Triangle with three instance variables: side1, side2, and side3, all of type double. 
-Create a method area() that calculates and prints the area of the triangle using Heron's formula, 
-create method displaySides() that prints the lengths of the sides.

-In a separate class named TriangleDemo, 
-write the main method. Within this method:
-Instantiate two objects of type Triangle.
-Assign the following values to tri1: side1 = 6.0, side2 = 8.0, side3 = 10.0.
-Assign the following values to tri2: side1 = 3.0, side2 = 4.0, side3 = 5.0.
-Call the area() and displaySides() methods on both tri1 and tri2.
- display the one with the largest area. */

class Triangle {
    double side1, side2, side3;

    
    double area() {
        double s = (side1 + side2 + side3) / 2;
        double a = Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
        System.out.println("Area = " + a);
        return a;
    }

    
    void displaySides() {
        System.out.println("Sides: " + side1 + ", " + side2 + ", " + side3);
    }
}

class TriangleDemo {
    public static void main(String args[]) {
        
        
        Triangle tri1 = new Triangle();
        tri1.side1 = 6.0;
        tri1.side2 = 8.0;
        tri1.side3 = 10.0;

        
        Triangle tri2 = new Triangle();
        tri2.side1 = 3.0;
        tri2.side2 = 4.0;
        tri2.side3 = 5.0;

        System.out.println("Triangle 1:");
        tri1.displaySides();
        double area1 = tri1.area();

        System.out.println("\nTriangle 2:");
        tri2.displaySides();
        double area2 = tri2.area();

        
        if (area1 > area2)
            System.out.println("\nTriangle 1 has the largest area.");
        else
            System.out.println("\nTriangle 2 has the largest area.");
    }
}