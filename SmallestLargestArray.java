public class SmallestLargestArray{
    public static void main(String args[]){
        int[] arr={10,70,60,30,5};
        int min=arr[0];
        int max=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
            if(arr[i]>max){
                max=arr[i];
            }
        }
            System.out.println("Largest Element is:"+max);
            System.out.println("Smallest Element is:"+min);
        
    }
}