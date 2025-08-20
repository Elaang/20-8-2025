public class AccountTest {
    public static void main(String[] args) {
        
        SavingsAccount sa01 = new SavingsAccount();
        sa01.balance = 2000;
        sa01.name = "Elang";
        sa01.interestRate = 20;
        sa01.deposit(100);

        SavingsAccount sa0002 = new SavingsAccount();
        sa0002.balance = 1000;
        sa0002.balance += sa0002.calcInterest();
        sa0002.name = "Dimas";
        sa0002.interestRate = 12;

        sa01.displayCustomer();
        sa0002.displayCustomer();
    }
}