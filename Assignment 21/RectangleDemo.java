/*-CreateCreate a class named "Rectangle" with two instance variables: length and width, both of type double. 
-create a method perimeter() that prints the perimeter of the rectangle,
-Create another method displayDimensions(),that prints the dimensions of the rectangle.

-In a separate class named RectangleDemo, write the main method. Within this method:
-Instantiate two objects of type Rectangle.
-Assign the following values to rect1: length = 12.0, width = 8.0.
-Assign the following values to rect2: length = 5.0, width = 3.0.
-Call the perimeter() and displayDimensions() methods on both rect1 and rect2.
- display the one with the largest Parimeter. */

class Rectangle {
    double length;
    double width;

    
    double perimeter() {
        double p = 2 * (length + width);
        System.out.println("Perimeter = " + p);
        return p;
    }

    
    void displayDimensions() {
        System.out.println("Length = " + length + ", Width = " + width);
    }
}

class RectangleDemo {
    public static void main(String args[]) {

        
        Rectangle rect1 = new Rectangle();
        rect1.length = 12.0;
        rect1.width = 8.0;

        
        Rectangle rect2 = new Rectangle();
        rect2.length = 5.0;
        rect2.width = 3.0;

        System.out.println("Rectangle 1:");
        rect1.displayDimensions();
        double p1 = rect1.perimeter();

        System.out.println("\nRectangle 2:");
        rect2.displayDimensions();
        double p2 = rect2.perimeter();

        
        if (p1 > p2)
            System.out.println("\nRectangle 1 has the largest perimeter.");
        else
            System.out.println("\nRectangle 2 has the largest perimeter.");
    }
}
