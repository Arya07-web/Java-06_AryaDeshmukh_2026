/*- Create class "Employee" with final variables:
   -  final EmployeeId
   - constructor which initialises it
   - Implement the method to getEmployeeId to return ID

*/

class Employee{
    private final int employeeId;

    public Employee(int e){
        employeeId = e;
    }

    public int getEmployeeId(){
        return employeeId;
    }
}

public class EmployeeTest{
    public static void main(String[]args){
        Employee e = new Employee(101);
        System.out.println("Employee id : "+e.getEmployeeId());
    }
}