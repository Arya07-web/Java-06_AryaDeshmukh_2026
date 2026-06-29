/*-Create a class "Multiplication", in which declare an integer variable num1, inside main() method assign num1 to 100. 
-Create an object of class "Example_1" which display the number num1 and Display it after multiplying it by 2. 
*/

class Multiplication{
    int num1;

    Multiplication(int n){
        num1 = n;
    }

    void display(){
        System.out.println("Num 1 : "+num1);
    }
    void display_after_multiply(){
        num1 = num1 * 2;
        System.out.println("Num1 * 2 : "+num1);
    }
}

public class Multiplication_Test{
    public static void main(String[]agrs){
        Multiplication m1 = new Multiplication(100);

        m1.display();

        m1.display_after_multiply();

    }
}