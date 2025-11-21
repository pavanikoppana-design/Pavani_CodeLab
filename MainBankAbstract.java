abstract class BankAccount{
    double balance=1000;
    public abstarct void calculateinterest();
    void dispalyBalance(){
        System.out.println("balance:"+balance);
    }
}
    class SavingAccount extends BankAccount{
        public void clalculateinterest(){
            double interest=balance*0.04;
            Sysetm.out.println("Svaing interest:"+interest);
                }
    }
    class CurrentAccount extends BankAccount {
    void calculateInterest() {
        System.out.println("No interest for Current Account.");
    }
}

public class MainBAnkAbstract {
    public static void main(String[] args) {
        BankAccount acc1 = new SavingsAccount();
        acc1.displayBalance();
        acc1.calculateInterest();

        BankAccount acc2 = new CurrentAccount();
        acc2.displayBalance();
        acc2.calculateInterest();
    }
}