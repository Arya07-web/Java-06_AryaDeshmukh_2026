/*- Create a class Circle which calculates area and circumference using constructor.
	- Input radius at runtime.
*/

import java.util.Scanner;

class Circle{
    float radius;
    double area;
    double circumference;

    Circle(float r){
        radius = r;
        area = 3.14 * radius * radius;
        circumference = 2  * 3.14 * radius;
    }

    void display(){
        System.out.println("Area of circle : "+area);
        System.out.println("Circumference of circle : "+circumference);
    }
}

public class Circle_Test{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        float radius;
        System.out.println("Enter radius of circle : ");
        radius = sc.nextFloat();

        Circle c = new Circle(radius);
        c.display();
    }
}