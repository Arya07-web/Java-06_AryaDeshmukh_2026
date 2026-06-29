/*Static Nested Class – Student & Marks

	- Create a class Student with a static nested class Marks.
	- Marks should store subject and score.
	- Add a method display() to print subject and score.
	- In main(), create multiple Student.Marks objects and display them.
*/

class Student{
    static class Marks{
        private String subject1;
        private int score;

        public Marks(String s , int m){
            subject1 = s;
            score = m;
        }

        public void display(){
            System.out.println("Subject name : "+subject1);
            System.out.println("Subject score : "+score);
        }
    }
}

public class StaticNestedClassDemo{
    public static void main(String[]args){
        Student.Marks m1 = new Student.Marks("English",98);
        Student.Marks m2 = new Student.Marks("Maths",88);
        Student.Marks m3 = new Student.Marks("Science",90);

        m1.display();
        m2.display();
        m3.display();
    }
}