/*

   - Create a class "CallByeValue" 
   - in main() method initialise a variable x to 10 and 
   - call the method changeValue() to change the value of x to 20
   - print the value of x 

    - After this declare ChangeValue() as static  and repeat the above steps 
*/

/*class CallByValue {
    void changeValue(int x) {
        x = 20; 
        System.out.println("Value of x inside changeValue(): " + x);
    }

    public static void main(String[] args) {
        int x = 10;
        System.out.println("Initial value of x: " + x);

        CallByValue obj = new CallByValue();
        obj.changeValue(x);

        System.out.println("Value of x after method call: " + x);
    }
}*/

class CallByValue {
    static void changeValue(int x) {
        x = 20; 
        System.out.println("Value of x inside static changeValue(): " + x);
    }

    public static void main(String[] args) {
        int x = 10;
        System.out.println("Initial value of x: " + x);

        CallByValue.changeValue(x); 
        System.out.println("Value of x after static method call: " + x);
    }
}

