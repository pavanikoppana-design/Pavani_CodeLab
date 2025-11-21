public class MInMaxArray{
    public static void main(String[] args){
        int[] arr={10,20,99,45,8};
        int max=0;
        int min=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("Maximum :"+max);
        System.out.println("Minimum:"+min);
    }
}