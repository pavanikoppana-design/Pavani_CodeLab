public class Divider{
    public static void main(String args[]){
        int n=15;
        if(n%3==0&&n%5==0)System.out.println("divisible by both");
        else if(n%3==0)System.out.println("divisible by 3");
        else if(n%5==0)System.out.println("divisible by 5");
        else System.out.println("not by both");
    }
    
}