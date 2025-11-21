public class Arraysum{
public static void main(String [] args){
    int[] arr={10,40,5,78,65};
    int sum=0;
    for(int i=0;i<arr.length;i++){
        sum+=arr[i];
    }
    System.out.println("Sum of array Elements:"+sum);
}
}