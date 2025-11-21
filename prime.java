public class prime{
    public static void main(String args[]){
        int n=29;
        if(n<=1){
            System.out.println(n+"is not prime");

        }else{
            boolean isprime=true;
            for(int i=2;i<=n/2;i++){
            if(n%i==0){
               isprime=false;
               break;
            }                                                                                                                                                  
            }
            if(isprime){

            
            System.out.println(n + "is a prime number");
            }
            else{
                System.out.println(n+"is not a prime number");
            }
        }
    }
}