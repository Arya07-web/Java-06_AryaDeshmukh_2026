import java.util.Scanner;

class Cube {
    int N;

    Cube(int N) {
        this.N = N;
    }

    void sumOfCubes() {
        int temp = N;
        int digit, sum = 0;

        while (temp > 0) {
            digit = temp % 10;          
            sum = sum + (digit * digit * digit); 
            temp = temp / 10;          
        }

        System.out.println("Sum of cubes of digits = " + sum);
    }
}

public class CubeTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        Cube c = new Cube(n);   
        c.sumOfCubes();

        sc.close();
    }
}