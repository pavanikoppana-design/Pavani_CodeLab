class Employee{
    private int id;
    private String name;
    private double salary;

    public Employee(int id,String name,double salary){
        this.id=id;
        this.name=name;
        setsalary(salary);
    }
    public double getsalary()
    {
        return salary;

    }
    public void setsalary(double salary){
        if(salary>=8000){
            this.salary=salary;

    }
    else{
        System.out.println("salary must be atlast 8000.setting to 8000");    }
}

public String getname(){
    return name;
}
public void dispalydetails(){
    System.out.println("iD"+id+"Name:"+name+"salary:"+salary);
}
}
 public class EncapEmployee{
    public static void main(String [] args){
        Employee e1=new Employee(123,"pavani",30000);
        e1. dispalydetails();
    }
 }