class Bank{
    int accountno;
    double balance;

    Bank(int a,double b){
        accountno=a;
        balance=b;
    }
    void deposit(double amount){
        balance+=amount;
    }
    void withdraw(double amount){
        if(balance>=amount){
            balance-=amount;
        }
        else{
            System.out.println("Insufficeint balance");
        }
        
    }
    void checkBalance(){
          System.out.println("Account " + accountno + " Balance: ₹" + balance);
    }
}
    public class Methodbank{
        public static void main(String[] args){
            Bank c=new Bank(123456,30000);
            c.deposit(5000);
            c.withdraw(10000);
            c.checkBalance();


        }
    }