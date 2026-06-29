
class Company {
    
    static String companyName;
    static int totalBranches = 0;

    public Company() {
        totalBranches++;
    }

    public static void showTotalBranches() {
        System.out.println("Total branches: " + totalBranches);
    }
}

// Test.java
public class CompanyTest {
    public static void main(String[] args) {
        Company.companyName = "TechCorp";

        Company branch1 = new Company();
        Company branch2 = new Company();
        Company branch3 = new Company();

        System.out.println("Branch 1 belongs to: " + Company.companyName);
        System.out.println("Branch 2 belongs to: " + Company.companyName);
        System.out.println("Branch 3 belongs to: " + Company.companyName);

        Company.showTotalBranches();

        Company.companyName = "NextGen Solutions";

        System.out.println("Branch 1 now belongs to: " + Company.companyName);
        System.out.println("Branch 2 now belongs to: " + Company.companyName);
        System.out.println("Branch 3 now belongs to: " + Company.companyName);

        Company.showTotalBranches();
    }
}

