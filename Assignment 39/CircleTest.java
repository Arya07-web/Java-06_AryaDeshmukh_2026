/*- create a class "Circle" having following members: 
	    - final double pi initialize to 3.14.
		- double CalculateArea(double radius): calculate and returns the area of circle using Pi constant. 
		- Try modifying the value of pi in constructor of another class and check what happens.
*/

class Circle{
    final double PI = 3.14;

    public double calculateArea(double radius){
        return (PI * radius * radius);
    }
}

class ChangePi extends Circle{
    public ChangePi(double radius){
        //PI = 3.142;  //error...cannot change value of final variable

        System.out.println("Area of circle : "+calculateArea(radius));
    }
}

public class CircleTest{
    public static void main(String[]args){
        ChangePi p = new ChangePi(5.5);
    }
}