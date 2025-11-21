class Circle{
    double radius;
    Circle(double r){
        radius=r;
    }
    double Area( ){
        return Math.PI*radius*radius;

    }
    double Circumference(){
        return 2*Math.PI*radius;
    }

}
    public class MethodCircle{
        public static void main(String[] args){
            Circle c1=new Circle(5);
            Circle c2=new Circle(6);
              System.out.println("Circle1 Area: " + c1.Area() + ", Circumference: " + c1.Circumference());
                System.out.println("Circle2 Area: " + c2.Area() + ", Circumference: " + c2.Circumference());
        }
    }