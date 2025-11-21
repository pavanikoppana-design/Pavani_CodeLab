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
}
public class Methodinterface{
    public static void main (String[] args){
        Animal a1=new Dog();
        a1.sound();
        a1.eat();
        Animal a2=new Cat();
        a2.sound();
        a2.eat();
    }
}