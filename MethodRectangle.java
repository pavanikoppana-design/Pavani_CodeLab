class Rectangle{
    double length;
    double breath;

    Rectangle(double l,double b){
    length=l;
    breath=b;
    }
    double area(){
        return length*breath;

    }
    
    double perimeter() {
        return 2 * (length + breath);
    }
}
    public class MethodRectangle{
        public static void main(String[] args){
            Rectangle r1=new Rectangle(5,6);
            Rectangle r2=new Rectangle(8,9);
            System.out.println("Rectangle1 Area: " + r1.area());
        System.out.println("Rectangle2 Area: " + r2.area());

        if (r1.area() > r2.area()) {
            System.out.println("Rectangle1 has bigger area");
        } else {
            System.out.println("Rectangle2 has bigger area");
        }
    }
}