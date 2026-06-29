/*
    - Create class "MathOperations1" with following member : 
        - Static counter: to track the no. of time a static method is called.
        - static int add(int a, int b):  sums two numbers and increments counter
		- int multiply(int a, int b): Returns the product of two numbers
		
	- Create another class "MathOperations2"	
	    - call add() twice and display counter 
		- Use an instance to call multiply() after the call add()
		- Display updated counter. 
		
*/

class MathOperations1{
    static int counter = 0;

    public static int add(int a , int b){
        int sum = a + b;
        counter++;
        return sum;
    }

    public int multiply(int a , int b){
        return (a * b);
    }
}

class MathOperations2{
    public static void main(String[]args){
        int ans1 = MathOperations1.add(1,2);
        int ans2 = MathOperations1.add(3,4);

        MathOperations1 obj = new MathOperations1();

        obj.multiply(7,8);
        
        System.out.println("Counter value : "+obj.counter);
    }
}