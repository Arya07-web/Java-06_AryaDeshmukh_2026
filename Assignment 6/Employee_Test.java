/*- Create a class Employee with name and basic salary. 
	- Constructor should calculate gross salary = basic salary + 20% HRA + 10% DA. */

import java.util.Scanner;

class Employee{
    float basic_salary;
    double gross_salary;

    Employee(float b){
        basic_salary = b;
        gross_salary = basic_salary + (0.20 * basic_salary) + (0.10 * basic_salary);
    }

    void display(){
        System.out.println("Gross salary of employe : "+gross_salary);
    }
}

public class Employee_Test{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        float basic_salary;
        System.out.println("Enter the basic salary of employee : ");
        basic_salary = sc.nextFloat();

        Employee e = new Employee(basic_salary);
        e.display();
    }
}