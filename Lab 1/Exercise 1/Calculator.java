class Calc{
    double perc;
    double area;
    double perimeter;
    double circumference;

    public void addition(int a , int b){
        System.out.println("Addition of "+a+" and "+b+" is : "+(a+b));
    }

    public void subtraction(int a , int b){
        System.out.println("Subtraction of "+a+" and "+b+" is : "+(a-b));
    }

    public void multiplication(int a , int b){
        System.out.println("Multiplication of "+a+" and "+b+" is : "+(a*b));
    }

    public void division(int a , int b){
        System.out.println("Division of "+a+" and "+b+" is : "+(a/b));
    }

    public void percentage(double m1 , double m2 , double m3){
        perc = (m1 + m2 + m3)/3;
        System.out.println("Percentage of "+m1+" , "+m2+" , "+m3+" is : "+perc);
    }

    public void rectangle(double length , double breadth){
        area = length * breadth;
        perimeter = 2*(length + breadth);
        System.out.println("Area of rectangle : "+area);
        System.out.println("Perimeter of rectangle : "+perimeter);
    }

    public void triangle(double s1 , double b , double h){
        area = 0.5 * b * h;
        perimeter = s1 + b + h;
        System.out.println("Area of Triangle : "+area);
        System.out.println("Perimeter of Triangle : "+perimeter);
    }

    public void circle(double radius){
        area = 3.14 * radius * radius;
        circumference = 2 * 3.14 * radius;
        System.out.println("Area of Circle : "+area);
        System.out.println("Circumference of Circle : "+circumference);
    }
}

public class Calculator{
    public static void main(String[]args){
        Calc obj = new Calc();

        obj.addition(1, 2);
        obj.subtraction(3, 4);
        obj.multiplication(7, 8);
        obj.division(10, 5);
        obj.percentage(96, 87, 76);
        obj.rectangle(7, 8);
        obj.triangle(5, 10, 100);
        obj.circle(5.5);
    }
}