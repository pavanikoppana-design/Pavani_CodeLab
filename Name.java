import java.util.Scanner;

import java.util.Scanner;

public class Hello{
public static void main(String args[]){
   Scanner sc= new Scanner(System.in);
   System.out.println("Enter Two numbers:");
   int a=sc.nextInt();
   int b=sc.nextInt();
   int sum=a+b;
   System.out.println("sum:"+ sum);
   sc.close();
}
}
