public class Largest{
    public static void main(String args[]){
        int x=10;
        int y=20;
        int z=15;
        int largest;
        if(x>=y&&x>=z){
            largest=x;
        }else if(y>=x&&y>=z){
            largest=y;
        }else{
            largest=z;
        }
        System.out.println("the largest number is"+largest);
        
    }
}