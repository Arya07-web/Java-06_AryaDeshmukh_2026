/*Stack Class Practice Question


	- Stack Creation
		- Write a Java class Stack that:
		- Uses an array of size 5.
		- Has methods push(int x) and pop() to insert and remove elements.
		- Print "Stack Overflow" if an element is pushed when full, and "Stack Underflow" if popped when empty.

	- Stack Operations with Display
		- Enhance the Stack class to include:
		- peek() → returns top element without removing.
		- isEmpty() and isFull() methods.
		- display() → prints all stack elements from top to bottom.
		- Test it in main(). */

class Stack {
    private int[] arr = new int[5]; 
    private int top = -1;           

    void push(int x) {
        if (isFull()) {
            System.out.println("Stack Overflow");
        } else {
            arr[++top] = x;
            System.out.println(x + " pushed into stack");
        }
    }

    int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1; 
        } else {
            int val = arr[top--];
            System.out.println(val + " popped from stack");
            return val;
        }
    }

    int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        } else {
            return arr[top];
        }
    }

    boolean isEmpty() {
        return top == -1;
    }

    boolean isFull() {
        return top == arr.length - 1;
    }

    void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Stack elements (top to bottom):");
            for (int i = top; i >= 0; i--) {
                System.out.println(arr[i]);
            }
        }
    }
}

public class StackDemo {
    public static void main(String[] args) {
        Stack s = new Stack();

        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);
        s.push(60);

        s.display();

        System.out.println("Top element is: " + s.peek());

        s.pop();
        s.pop();
        s.pop();
        s.pop();
        s.pop();
        s.pop(); 
        s.display();
    }
}
