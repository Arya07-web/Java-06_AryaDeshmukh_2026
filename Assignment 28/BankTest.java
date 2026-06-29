/*Bank Account Tracker

	- Create a BankAccount class.
	- Each account has an accountNumber (auto-generated using a static variable, starts from 10001).
	- A static variable should keep track of the total accounts created.
	- A static method showTotalAccounts() displays the count.
*/

class BankAccount {
    private int accountNumber;           
    private static int nextAccountNumber = 10001; 
    private static int totalAccounts = 0;         

    public BankAccount() {
        accountNumber = nextAccountNumber++;
        totalAccounts++;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public static void showTotalAccounts() {
        System.out.println("Total accounts created: " + totalAccounts);
    }
}

// Test.java
public class BankTest {
    public static void main(String[] args) {
        
        BankAccount acc1 = new BankAccount();
        BankAccount acc2 = new BankAccount();
        BankAccount acc3 = new BankAccount();

        System.out.println("Account 1 Number: " + acc1.getAccountNumber());
        System.out.println("Account 2 Number: " + acc2.getAccountNumber());
        System.out.println("Account 3 Number: " + acc3.getAccountNumber());

        BankAccount.showTotalAccounts();
    }
}
