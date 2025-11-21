public class ArrayMin{
    public static void main(String args[]){
        int[] arr={10,20,40,77,80,1};
        int min=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("Minimum Element is:"+min);
    }
}