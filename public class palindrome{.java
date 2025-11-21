public class palindrome{
    public static void main(String args[]){
        int num=232;
        int original=num;
        int rev=0;
        while(num!=0){
            int digit=num%10;
            rev=rev*10+digit;
            num=num/10;
        }
            if(rev==original){
                System.out.println("palindrome");
            }else{
                System.out.println("not a palindrome");
            }
        }
    }
}