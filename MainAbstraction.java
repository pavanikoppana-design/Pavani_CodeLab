abstract class Shape{
    public abstract void area();
}
class Circle extends Shape{
    int r=5;
    public void area(){
        System.out.println("circle area ="+(3.14*r*r));
    }
}
class Rectangle extends Shape{
    int l=4,w=6;
    public void area(){
        System.out.println("Rectangle area="+(l*w));
    }
}
public class MainAbstraction{
    public static void main(String[] args) {
        Shape s1=new Circle();
        s1.area();
        Shape s2=new Rectangle();
        s2.area();
    }
}