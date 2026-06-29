/*Local Inner Class in Method – Bank Loan

	- Create a class Bank with a method calculateLoan(int amount).
	- Inside it, define a local inner class Interest that calculates 10% interest on the loan.
	- Display the loan amount and total repayment. */

class Bank {
    void calculateLoan(int amount) {
        class Interest {
            double getInterest() {
                return amount * 0.10; // 10% interest
            }
        }

        
        Interest interest = new Interest();
        double interestAmount = interest.getInterest();
        double totalRepayment = amount + interestAmount;

        
        System.out.println("Loan Amount: " + amount);
        System.out.println("Interest (10%): " + interestAmount);
        System.out.println("Total Repayment: " + totalRepayment);
    }
}

public class LocalInnerClassDemo {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.calculateLoan(10000); 
    }
}
