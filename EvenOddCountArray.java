public class EvenOddCountArray{
    public static void main(String[] args){
        int[] arr={10,11,34,5,8,9};
        int evencount=0, oddcount=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                evencount++;
            }
            else{
                oddcount++;
            }
        }
        System.out.println(evencount);
        System.out.println(oddcount);
    }
}