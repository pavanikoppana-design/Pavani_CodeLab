class Employee{
    String name;
    double salary;

    Employee(String n,double s){
        name=n;
        salary=s;
    }
    void hyke(double amount){
        salary+=amount;
    }
    void display(){
    System.out.println("employee: "+ name + "earns "+ salary );

    }
}
    public class Main5{
        public static void main(String[] args){
            Employee e=new Employee("pavani",40000);
            e.display();
            e.hyke(5000);
            e.display();

        }
    }