import java.util.Scanner;
public class PNZScanner{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number:");
        int n=sc.nextInt();
        if(n<1){
            System.out.println("negative");
        }else if(n>1){
            System.out.println("positive");

        }else{
            System.out.println("zero");
        }
        
           }
}