/*Create class "Student" with following variables: 
	   - name
	   - RollNo
	   - grade
	   - age
	- Write a method to store & print the correct grade formate for each students. 
    - Create an object to call that method using different format that getGrade()
      which having different parameters eg. Character, string, integer. 	
*/

class Student {
    private String name;
    private int rollNo;
    private String grade;
    private int age;

    public Student(String name, int rollNo, int age) {
        this.name = name;
        this.rollNo = rollNo;
        this.age = age;
    }

    public void getGrade(char gradeChar) {
        this.grade = String.valueOf(gradeChar);
    }

    public void getGrade(String gradeStr) {
        this.grade = gradeStr;
    }

    public void getGrade(int gradeInt) {
        switch (gradeInt) {
            case 1: this.grade = "A"; break;
            case 2: this.grade = "B"; break;
            case 3: this.grade = "C"; break;
            case 4: this.grade = "D"; break;
            default: this.grade = "Invalid"; break;
        }
    }

    public void showDetails() {
        System.out.println("Name: " + name + ", Roll No: " + rollNo + ", Age: " + age + ", Grade: " + grade);
    }
}

public class StudentTest {
    public static void main(String[] args) {
        Student s1 = new Student("Arya", 101, 20);
        Student s2 = new Student("Ravi", 102, 21);
        Student s3 = new Student("Meera", 103, 19);

        s1.getGrade('A');          
        s2.getGrade("Excellent");  
        s3.getGrade(2);            

        s1.showDetails();
        s2.showDetails();
        s3.showDetails();
    }
}

