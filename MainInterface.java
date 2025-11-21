interface Animal{
    void sound();
    void eat();
}
class Dog implements Animal{
    public void sound(){
    System.out.println("Dog Barks Bow bow");
    }
    public void eat(){
    System.out.println("Dog eats bones");
    }
}
class Cat implements Animal{
    public void sound(){
    System.out.println("Cat Meows");
    }
    public void eat(){
    System.out.println("Cat drinks Milk");
}
public class Main{
    public static void main (String[] args){
        Animal A1=new Dog();
        A1.sound();
        A1.eat();
        Animal A2=new Cat();
        A2.sound();
        A2.eat();
    }
}