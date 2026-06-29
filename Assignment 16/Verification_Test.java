/*Create a class "Verification", in which assign a value to an integer variable and check whether the value is greater than 100. 
Create an object of class "Example_1" which prints "The number num1 is greater than 100" if the number is greater than 100, and "The number num1 is less than 100" if the number is less than 100.  
*/

import java.util.Scanner;

class Verification{
    int num1;

    Verification(int n){
        num1 = n;
    }

    void display(){
        if(num1 > 100)
            System.out.println("Num1 is greater than 100");
        else
            System.out.println("Num1 is less than 100");
    }
}

public class Verification_Test{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        int n;
        System.out.println("Enter any number : ");
        n = sc.nextInt();

        Verification v = new Verification(n);
        v.display();
    }
}