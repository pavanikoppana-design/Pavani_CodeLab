abstract class Bank{
    public abstract void loan();

    public void display(){
        System.out.println("Welcome to the Bank");
    }

}
    class SBI extends Bank(){
        public void loan();
        System.out.println("our Bank offers 8% interest on loan");
    }
    class ICICI extends Bank(){
        public void loan();
        System.out.println("Our Bnak Offers 10% interest on laon");

    }
    public class AbstractBank {
    public static void main(String[] args) {
        Bank b1 = new SBI();   // reference = parent, object = child
        b1.display();
        b1.loan();

        Bank b2 = new ICICI();
        b2.display();
        b2.loan();
    }
}