/*
    Create a class Student having variables:
	- name
	- RollNo
	- age
	
	- Create 3 objects of  class "Student".
	- assign  values for class members. 
    - Create 2 objects using Parameterized constructor
    - create 1 object using Default constructor. 
 
    - Display if the student is applicable for Leadership  
*/ 
    

import java.util.Scanner;

class Student{
    String name;
    int rollno;
    int age;

    Student()
    {
        name = "none";
        rollno = 0;
        age = 0;
    }

    Student(String n , int r , int a)
    {
        name = n;
        rollno = r;
        age = a;
    }

    void display(){
        if(age > 18){
            System.out.println("Student could be a leader");
            System.out.println("Displaying student details : ");
            System.out.println("name : "+name);
            System.out.println("Roll no : "+rollno);
            System.out.println("age : "+age);
        }
        else{
            System.out.println("Student couldn't be a leader");
        }
    }    
}


public class assignment1{
    public static void main(String[]args){
        Student s1 = new Student();
        Student s2 = new Student("Arya",26,21);
        Student s3 = new Student("Mrunali",02,21);

        s1.display();
        System.out.println("\n");
        s2.display();
        System.out.println("\n");
        s3.display();
    }
}
