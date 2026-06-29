/*Employee ID Generator
	Create an Employee class.
	Each employee should have a unique employeeID starting from 101.
	Skip IDs that are multiples of 7.
	Add a static method to print how many employees are created.
*/

class Employee{
    static int empId = 100;
    static int totalEmp = 0;

    public static void totalEmployees(){
        System.out.println(" Total employees created : "+totalEmp);
    }

    public static void employeeId(){
        empId++;
        if(empId % 7 == 0)
            empId++;

        totalEmp++;
        System.out.println("Employee id : "+empId);
    }
}

public class EmployeeTest{
    public static void main(String[]args){

        Employee.employeeId();
        Employee.employeeId();
        Employee.employeeId();
        Employee.employeeId();
        Employee.employeeId();
        Employee.employeeId();
        Employee.employeeId();
        Employee.employeeId();
        Employee.employeeId();
        Employee.employeeId();

        Employee.totalEmployees();
    }
}