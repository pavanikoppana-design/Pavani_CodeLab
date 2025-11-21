class Car{
    String brand;
    double speed;
     
    Car(String b,double s){
        brand=b;
        speed=s;

    }
    void accelerate(){
    speed+=10;
    }
    void brake(){
        speed-=10;
    }
   void display() {
        System.out.println(brand + " Speed: " + speed);
    }
}
    public class Methodcar{
        public static void main(String[] args){
            Car c1=new Car("skoda",60);
            c1.display();
            c1.accelerate();
            c1.display();
            c1.brake();
            c1.display();
        }

    }