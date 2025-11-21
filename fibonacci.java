public class fibonacci{
    public static void main(String args[]){
        int a=0;
        int b=1;
        int n=10;
        System.out.println(a+" "+b+" ");
        for(int i=3;i<=n;i++){
            int next=a+b;
            System.out.println(next+" ");
            a=b;
            b=next;

        }
    }
}