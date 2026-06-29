/*- Create a class BankAccount with account number, holder name, and balance.
- Implement deposit and withdraw methods.
- Display updated balance after each transaction.
*/

class BankAccount{
    int accountNumber;
    String holderName;
    double balance;

    BankAccount(int a,String h , double b){
        accountNumber = a;
        holderName = h;
        balance = b;
    }

    void deposit(double amount){
        balance = balance + amount;
    }

    void withdraw(double amount){
        balance = balance - amount;
    }

    void display(){
        System.out.println("Account Nuber : "+accountNumber);
        System.out.println("Holder name : "+holderName);
    }

    void display_balance(){
        System.out.println("Balance : "+balance);
    }
}

public class Bank_Test{
    public static void main(String[]args){
        BankAccount b1 = new BankAccount(12345,"Arya",10000.56);

        System.out.println("Account details before any transaction : ");
        b1.display();
        b1.display_balance();

        b1.deposit(1000);
        System.out.println("\nBalance after deposit transaction : ");
        b1.display_balance();

        b1.withdraw(500);
        System.out.println("\nBalance after withdraw transaction : ");
        b1.display_balance();

    }
}