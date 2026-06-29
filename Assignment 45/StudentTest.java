/**** Overloading with different return types
	
    - Create Two methods getInfo() in class "Student" 
    - One method returns string of student name
	- another method returns integer type variable age. 
	
	- Attempt to overload the methods and observe the error and try to understand 
	  the cause that why java does not allow method overloading purely based on return type. */

class Student{
    private String name;
    private int age;

    public Student(String n , int a){
        name = n;
        age = a;
    }

    /*public String getInfo(){   //error......cannot overload based on return type
        return name;
    }

    public int getInfo(){  //error.......cannot overload based on return type
        return age;
    }
    */
}


public class StudentTest{
    public static void main(String[]args){
        Student s = new Student("arya" , 21);
        //s.getInfo();  //ambiguity
    }
}