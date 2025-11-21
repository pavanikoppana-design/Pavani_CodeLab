import java.util.Scanner;
public class Hello{
   public static void main(String args[]){
      Scanner sc=new Scanner(System.in);
      System.out.println("enter three numbers:");
      int a=sc.nextInt();
      int b=sc.nextInt();
      int c=sc.nextInt();
      int largest;
      if(a>=b&&a>=c){
         largest=a;
      }else if (b>=a&&b>=c)
      {
         largest=b;
      }
      else{
         largest=c;
      }
      System.out.println(" the largest number is:"+largest);



      
          
      

   }
}