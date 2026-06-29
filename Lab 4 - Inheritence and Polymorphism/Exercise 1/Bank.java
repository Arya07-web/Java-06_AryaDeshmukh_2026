class Person{
    private String name;
    private float age;

    public void setName(String name){
        this.name = name;
    }

    public void setAge(float age){
        this.age = age;
    }

    public String getName(){
        return name;
    }

    public float getAge(){
        return age;
    }
}

class Account{
    private static int count = 10000;
    private long accNum;
    private double balance;
    private Person owner;

    public Account(Person owner , double balance){
        accNum = ++count;
        this.owner = owner;

        if(balance < 500){
            System.out.println("Initial deposit too low. Setting balance to minimum INR 500.");
            balance = 500;
        }
        else
            this.balance = balance;
    }

    public void deposit(double amount){
        balance += amount;
    }

    public boolean withdraw(double amount){
        if(balance - amount < 500){
            System.out.println("Withdrawal denied! Minimum balance of INR 500 must remain.");
            return false;
        }
        else{
            balance -= amount;
            System.out.println(balance+" withdraw successfully");
            return true;
        }
    }

    public double getBalance(){
        return balance;
    }
}

class SavingsAccount extends Account{
    final double miniBalance;

    SavingsAccount(Person owner , double balance){
        super(owner , balance);
        miniBalance = 500;
    }
    @Override
    public boolean withdraw(double amount){
        double balance = getBalance();
        if(balance - amount < 500){
            System.out.println("Withdrawal denied! Minimum balance of INR 500 must remain.");
            return false;
        }
        else{
            balance -= amount;
            System.out.println(balance+" withdraw successfully");
            return true;
        }
    }
}

class CurrentAccount extends Account{
    double overDraft;

    CurrentAccount(Person owner , double balance , double o){
        super(owner , balance);
        overDraft = o;
    }

    public boolean withdraw(double amount){
        double balance = getBalance();
        if((balance + overDraft) < amount){
            System.out.println("Cannot withdraw");
            return false;
        }
        else{
            System.out.println("Withdraw done successfully");
            return true;
        }
    }
}

public class Bank{
    public static void main(String[]args){
        Person p1 = new Person();
        p1.setName("Smith");

        Person p2 = new Person();
        p2.setName("Kathy");

        Account a1 = new Account(p1,2000);
        Account a2 = new Account(p2 , 3000);

        a1.deposit(2000);
        a2.withdraw(2000);

        System.out.println("Smith's updated balance : "+a1.getBalance());
        System.out.println("Kathy's updated balance : "+a2.getBalance());

        SavingsAccount s = new SavingsAccount(p1 , 2000);
        s.withdraw(700);

        CurrentAccount c = new CurrentAccount(p2, 3000, 1000);
        c.withdraw(5000);
    }
}