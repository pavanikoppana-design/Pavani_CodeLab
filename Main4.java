class Student{
    String name;
    int marks;

    Student(String n,int m){
        name=n;
        marks=m;


    }
    void grade(){
        if(marks>=35){
            System.out.println(name+"Result is:"+"passed");

        }
        else{
            System.out.println("failed");

        }
    }
}
    public class Main4{
        public static void main(String[] args){
            Student s= new Student("Amulya",95);
            s.grade();
        }
    }
