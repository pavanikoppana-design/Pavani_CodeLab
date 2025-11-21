class Bank{
    private int accountno;
    private double balance;

    public Bank(int accountno,double initialbalance){
        this.accountno=accountno;
        if(initialbalance>=0){
            this.balance=initialbalance;

        }else{
            this.balance=0;
            System.out.println("balance should not be negitive");
        }
    }
        public void deposit(double amount){
            if(amount>0){
            balance+=amount;
            System.out.println("Deposited:"+amount);
            }
            else{
                System.out.println("Deposited amount sgould be positive");
            }
        }
        public void withdraw(double amount){
            if(amount>0&&amount<=balance){
                balance-=amount;
                System.out.println("withdraw:"+amount);
            }
            else{
                System.out.println("insufficient balance");
            }

        }
        public double getbalance(){
            return balance;
        }
    }
    public class EncapsulationBank{
        public static void main(String[] args){
            Bank b=new Bank(12345,20000);
            b.deposit(5000);
            b.withdraw(22000);
            b.withdraw(5000);
            System.out.println("Remaining Balance:"+b.getbalance());

        }
    }
    
