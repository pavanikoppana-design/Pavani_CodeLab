public class Fact{
    public static void main(String args[]){
        int num=6;
        int fact=1;
        int i=1;
        do{
            fact*=i;
            i++;
        
        }
        while(i<=num);
        System.out.println("factorial of" +num+ "is "+"="+fact);
    }
}