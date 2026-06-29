/*Inner Class – Company & Employee

	- Create a class Company with an instance variable companyName.
	- Define an inner class Employee with variables empName and salary.
	- Add a method showDetails() that prints employee name, salary, and company name.
	- In main(), create a Company and add employees to it.
*/

class Company{
    private String companyName;

    public void setCompanyName(String c){
        companyName = c;
    }

    class Employee{
        private String empName;
        private double salary;

        public Employee(String n , double s){
            empName = n;
            salary = s;
        }

        public void showDetails(){
            System.out.println("Employee Name : "+empName);
            System.out.println("Salary : "+salary);
            System.out.println("Company name : "+companyName);
        }
    }
}

public class InnerClassDemo{
    public static void main(String[]args){
        Company c = new Company();

        c.setCompanyName("Infosys");

        Company.Employee e1 = c.new Employee("Arya", 1000000);
        Company.Employee e2 = c.new Employee("Mruali", 2000000);
        Company.Employee e3 = c.new Employee("Vaishali", 3000000);

        e1.showDetails();
        System.out.println();

        e2.showDetails();
        System.out.println();
        
        e3.showDetails();
    }
}