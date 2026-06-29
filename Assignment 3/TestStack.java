/*Stack
	- Implement class "Stack". 
	- No of elements = 10. 
	- Methods:  
	       - Push(): to insert an element
		   - item(): to add an integer to stack
		   - Pop(): to remove an element.
 	- return the top integer. 
	- Ensure that stack will handle the overflow and underflow conditions with appropriate methods.
	- Write a class "TestStack" to demonstrate pushing and poping values from two stacks.
 */


class Stack{
    int [] arr = new int[10];
    int top = -1;

    void push(int data){
        if(top == 9){
            System.out.println("\nStack is overflow");
            return;
        }
        top++;
        arr[top] = data;
        System.out.println("\n"+data + " added to stack successfully");
    }

    int item(){
        if(top == -1){
            System.out.println("\nStack underflow");
            return -1;
        }
        return arr[top];
    }

    void pop(){
        if(top == -1){
            System.out.println("\nStack underflow");
            return;
        }
        System.out.println("\n"+arr[top]+" poped successfully");
        top--;
    }

    void display(){
        System.out.println("\nDisplaying stack : ");
        for(int i = top ; i>=0; i--)
            System.out.println(arr[i] + " ");
    }
}

public class TestStack{
    public static void main(String[]args){
        Stack s1 = new Stack();
        s1.push(1);
        s1.push(2);
        s1.push(3);
        s1.push(4);
        s1.push(5);
        s1.push(6);
        s1.push(7);
        s1.push(8);
        s1.push(9);
        s1.push(10);
        s1.push(11);

        s1.display();

        s1.item();
        s1.pop();
        s1.pop();
        s1.display();
    }
}